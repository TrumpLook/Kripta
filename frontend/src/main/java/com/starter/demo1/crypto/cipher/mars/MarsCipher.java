package com.starter.demo1.crypto.cipher.mars;

import com.starter.demo1.crypto.KeyGenerator;
import com.starter.demo1.crypto.SymmetricCipher;
import com.starter.demo1.crypto.cipher.mars.key.MarsKeyGenerator;

import java.util.List;
import java.util.Objects;

/**
 * Полная реализация MARS для одного 128-битного блока.
 *
 * Реализует интерфейс SymmetricCipher (init/ encrypt / decrypt / getBlockSize).
 *
 * Зависимости:
 *  - KeyGenerator (должен возвращать 40 раундовых слов K[0..39] в виде List<byte[]>,
 *    где каждое byte[4] — little-endian представление слова)
 *  - MarsSBox.S — массив из 512 int (S-box MARS)
 *
 * Примечание: этот класс работает с одиночными блоками по 16 байт (128 бит).
 * Для режимов (CBC, CTR и т.д.) делай обёртку сверху.
 */
public class MarsCipher implements SymmetricCipher {
    private static final int BLOCK_SIZE = 16; // 128 бит

    private final KeyGenerator keyGenerator;
    private List<byte[]> roundKeys; // K[0..39] как byte[4] little-endian
    // cached int view
    private int[] K = new int[40];

    public MarsCipher(KeyGenerator keyGenerator) {
        this.keyGenerator = Objects.requireNonNull(keyGenerator, "keyGenerator");
    }

    public MarsCipher(byte[] key) {
        this(new MarsKeyGenerator());
        init(key);
    }

    @Override
    public void init(byte[] key) {
        if (key == null) throw new IllegalArgumentException("key == null");
        this.roundKeys = keyGenerator.generateRoundKeys(key);
        if (roundKeys == null || roundKeys.size() != 40)
            throw new IllegalArgumentException("KeyGenerator must produce 40 round keys");

        for (int i = 0; i < 40; i++) {
            byte[] b = roundKeys.get(i);
            if (b == null || b.length != 4)
                throw new IllegalArgumentException("roundKeys[" + i + "] must be 4 bytes");
            K[i] = (b[0] & 0xFF) | ((b[1] & 0xFF) << 8) | ((b[2] & 0xFF) << 16) | ((b[3] & 0xFF) << 24);
        }
    }

    @Override
    public byte[] encrypt(byte[] data) {
        if (roundKeys == null) throw new IllegalStateException("Cipher not initialized (call init(key))");
        if (data == null) throw new IllegalArgumentException("data == null");
        if (data.length != BLOCK_SIZE) throw new IllegalArgumentException("encrypt: block must be 16 bytes");

        int[] dataWords = bytesToWords(data); // A,B,C,D
        // Initial whitening: add K0..K3
        dataWords[0] = dataWords[0] + K[0];
        dataWords[1] = dataWords[1] + K[1];
        dataWords[2] = dataWords[2] + K[2];
        dataWords[3] = dataWords[3] + K[3];

        // Forward mixing (8 rounds implemented as in specification reference)
        forwardMixRounds(dataWords);

        // Core 16 rounds
        for (int i = 0; i < 16; i++) {
            int src = i & 3;               // source index cycles 0..3
            int dst1 = (i + 1) & 3;
            int dst2 = (i + 2) & 3;
            int dst3 = (i + 3) & 3;

            int x = dataWords[src];

            int[] e = E_func(x, K[2 * i + 4], K[2 * i + 5]); // uses K[4..35] across rounds
            int L = e[0];
            int M = e[1];
            int R = e[2];

            dataWords[dst2] = dataWords[dst2] + M;
            dataWords[src] = rotl(dataWords[src], 13);

            if (i < 8) { // forward mode for first 8 rounds
                dataWords[dst1] = dataWords[dst1] + L;
                dataWords[dst3] = dataWords[dst3] ^ R;
            } else {     // backward mode for last 8 rounds
                dataWords[dst3] = dataWords[dst3] + L;
                dataWords[dst1] = dataWords[dst1] ^ R;
            }
        }

        // Backward mixing (inverse of forward mixing sequence)
        backwardMixRounds(dataWords);

        // Final whitening: subtract K36..K39
        dataWords[0] = dataWords[0] - K[36];
        dataWords[1] = dataWords[1] - K[37];
        dataWords[2] = dataWords[2] - K[38];
        dataWords[3] = dataWords[3] - K[39];

        return wordsToBytes(dataWords);
    }

    @Override
    public byte[] decrypt(byte[] data) {
        if (roundKeys == null) throw new IllegalStateException("Cipher not initialized (call init(key))");
        if (data == null) throw new IllegalArgumentException("data == null");
        if (data.length != BLOCK_SIZE) throw new IllegalArgumentException("decrypt: block must be 16 bytes");

        int[] dataWords = bytesToWords(data); // A,B,C,D

        // Inverse final whitening: add K36..K39
        dataWords[0] = dataWords[0] + K[36];
        dataWords[1] = dataWords[1] + K[37];
        dataWords[2] = dataWords[2] + K[38];
        dataWords[3] = dataWords[3] + K[39];

        // Inverse of backwardMix: perform forward-mix-like steps in reverse (as in reference)
        inverseBackwardMix_asForwardMix(dataWords);

        // Inverse core rounds (run core rounds in reverse)
        for (int i = 15; i >= 0; i--) {
            int src = i & 3;
            int dst1 = (i + 3) & 3;
            int dst2 = (i + 2) & 3;
            int dst3 = (i + 1) & 3;

            // reverse rotation
            dataWords[src] = rotr(dataWords[src], 13);

            int[] e = E_func(dataWords[src], K[2 * i + 4], K[2 * i + 5]);
            int L = e[0];
            int M = e[1];
            int R = e[2];

            dataWords[dst2] = dataWords[dst2] - M;

            if (i >= 8) { // this corresponds to forward-mode in encryption order, so reverse accordingly
                dataWords[dst1] = dataWords[dst1] - L;
                dataWords[dst3] = dataWords[dst3] ^ R;
            } else {
                dataWords[dst3] = dataWords[dst3] - L;
                dataWords[dst1] = dataWords[dst1] ^ R;
            }
        }

        // Inverse of forward mixing sequence
        inverseForwardMix_asBackwardMix(dataWords);

        // Inverse initial whitening (subtract K0..K3)
        dataWords[0] = dataWords[0] - K[0];
        dataWords[1] = dataWords[1] - K[1];
        dataWords[2] = dataWords[2] - K[2];
        dataWords[3] = dataWords[3] - K[3];

        return wordsToBytes(dataWords);
    }

    @Override
    public int getBlockSize() {
        return BLOCK_SIZE;
    }

    // ------------------ Helpers and primitives ------------------

    // convert bytes[16] little-endian -> 4 x int (words)
    private static int[] bytesToWords(byte[] in) {
        int[] w = new int[4];
        for (int i = 0; i < 4; i++) {
            w[i] = (in[4 * i] & 0xFF)
                    | ((in[4 * i + 1] & 0xFF) << 8)
                    | ((in[4 * i + 2] & 0xFF) << 16)
                    | ((in[4 * i + 3] & 0xFF) << 24);
        }
        return w;
    }

    private static byte[] wordsToBytes(int[] w) {
        byte[] out = new byte[16];
        for (int i = 0; i < 4; i++) {
            out[4 * i] = (byte) (w[i]);
            out[4 * i + 1] = (byte) (w[i] >>> 8);
            out[4 * i + 2] = (byte) (w[i] >>> 16);
            out[4 * i + 3] = (byte) (w[i] >>> 24);
        }
        return out;
    }

    private static int rotl(int x, int r) {
        return (x << r) | (x >>> (32 - r));
    }

    private static int rotr(int x, int r) {
        return (x >>> r) | (x << (32 - r));
    }

    // ------------------ Mixing rounds (forward/backward) ------------------
    // These functions implement the same mixing logic as in common MARS reference code.

    // forward mixing sequence as in reference (two passes of 4 forward_mix_rounds + adds)
    private void forwardMixRounds(int[] data) {
        for (int pass = 0; pass < 2; pass++) {
            forward_mix_round(data, 0, 1, 2, 3);
            data[0] = data[0] + data[3];
            forward_mix_round(data, 1, 2, 3, 0);
            data[1] = data[1] + data[2];
            forward_mix_round(data, 2, 3, 0, 1);
            forward_mix_round(data, 3, 0, 1, 2);
        }
    }

    private void backwardMixRounds(int[] data) {
        for (int pass = 0; pass < 2; pass++) {
            backwards_mix_round(data, 0, 1, 2, 3);
            backwards_mix_round(data, 1, 2, 3, 0);
            data[2] = data[2] - data[1];
            backwards_mix_round(data, 2, 3, 0, 1);
            data[3] = data[3] - data[0];
            backwards_mix_round(data, 3, 0, 1, 2);
        }
    }

    // forward mix primitive (uses MarsSBox.S)
    private void forward_mix_round(int[] data, int src, int dst1, int dst2, int dst3) {
        int i0 = data[src] & 0xFF;          // lowest byte
        int i1 = (data[src] >>> 8) & 0xFF;  // 2nd byte
        int i2 = (data[src] >>> 16) & 0xFF; // 3rd byte
        int i3 = (data[src] >>> 24) & 0xFF; // highest byte

        data[dst1] ^= MarsSBox.S[i0];
        data[dst1] = data[dst1] + MarsSBox.S[i1 + 256];
        data[dst2] = data[dst2] + MarsSBox.S[i2];
        data[dst3] ^= MarsSBox.S[i3 + 256];

        data[src] = rotr(data[src], 24); // rightRotate 24 (same as rotl 8)
    }

    // backward mix primitive (inverse-like)
    private void backwards_mix_round(int[] data, int src, int dst1, int dst2, int dst3) {
        int i0 = data[src] & 0xFF;
        int i1 = (data[src] >>> 8) & 0xFF;
        int i2 = (data[src] >>> 16) & 0xFF;
        int i3 = (data[src] >>> 24) & 0xFF;

        data[dst1] ^= MarsSBox.S[i0 + 256];
        data[dst2] = data[dst2] - MarsSBox.S[i3];
        data[dst3] = data[dst3] - MarsSBox.S[i2 + 256];
        data[dst3] ^= MarsSBox.S[i1];

        data[src] = rotl(data[src], 24);
    }

    // These two helpers apply the inverse mixing ordering used during decrypt.
    // The reference implementation uses carefully ordered calls; here we implement
    // the inverse mixing by following the encryption mixing sequence but reversed.
    private void inverseBackwardMix_asForwardMix(int[] data) {
        // This reproduces the "two mixing rounds" that encryption does on decrypt path
        // Equivalent to the initial forward mixing used in the reference decrypt implementation.
        for (int i = 0; i < 2; i++) {
            // these calls mirror the way reference uses forward_mix_round to invert
            forward_mix_round(data, 3, 2, 1, 0);
            data[3] = data[3] + data[0];
            forward_mix_round(data, 2, 1, 0, 3);
            data[2] = data[2] + data[1];
            forward_mix_round(data, 1, 0, 3, 2);
            forward_mix_round(data, 0, 3, 2, 1);
        }
    }

    private void inverseForwardMix_asBackwardMix(int[] data) {
        // Mirror of encrypt's forwardMixRounds: do the two inverse-mixing rounds
        for (int i = 0; i < 2; i++) {
            backwards_mix_round(data, 3, 2, 1, 0);
            backwards_mix_round(data, 2, 1, 0, 3);
            data[1] = data[1] - data[2];
            backwards_mix_round(data, 1, 0, 3, 2);
            data[0] = data[0] - data[3];
            backwards_mix_round(data, 0, 3, 2, 1);
        }
    }

    // ------------------ E-function ------------------
    // returns int[]{L, M, R} as in spec
    private int[] E_func(int in, int k1, int k2) {
        int M = in + k1; // mod 2^32
        // R = (in << 13 | in >>> 19) * k2  (multiplication mod 2^32)
        int shifted = rotl(in, 13);
        long prod = (shifted & 0xFFFFFFFFL) * (k2 & 0xFFFFFFFFL);
        int R = (int) prod;

        int i = M & 0x1FF;      // 9 low bits
        int L = MarsSBox.S[i];

        R = rotl(R, 5);
        int r = R & 0x1F;
        M = rotl(M, r);

        L ^= R;
        R = rotl(R, 5);
        L ^= R;
        r = R & 0x1F;
        L = rotl(L, r);

        return new int[]{L, M, R};
    }
}


