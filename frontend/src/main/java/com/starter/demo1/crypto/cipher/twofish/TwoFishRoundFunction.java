package com.starter.demo1.crypto.cipher.twofish;

import de.scravy.pair.Pair;

public class TwoFishRoundFunction {

    private final int mask = 0x169;

    /**
     * Основная функция шифрования одного раунда
     */
    public byte[] performEncryptionConversion(byte[] bytes, Pair<Integer, Integer> roundKeys, int[] S) {
        int R0 = (bytes[0] & 0xFF) | ((bytes[1] & 0xFF) << 8) | ((bytes[2] & 0xFF) << 16) | ((bytes[3] & 0xFF) << 24);
        int R1 = (bytes[4] & 0xFF) | ((bytes[5] & 0xFF) << 8) | ((bytes[6] & 0xFF) << 16) | ((bytes[7] & 0xFF) << 24);

        int T0 = h(R0, S, mask);
        int T1 = h(ROL(R1, 8), S, mask);

        int F0 = (T0 + T1 + roundKeys.getFirst());
        int F1 = (T0 + 2 * T1 + roundKeys.getSecond());

        byte[] out = new byte[8];
        for (int i = 0; i < 4; i++) {
            out[i] = (byte) (F0 >>> (8 * i));
            out[4 + i] = (byte) (F1 >>> (8 * i));
        }
        return out;
    }

    /**
     * Циклический сдвиг влево
     */
    private static int ROL(int value, int bits) {
        return (value << bits) | (value >>> (32 - bits));
    }

    /**
     * Нелинейная функция h (упрощённый вариант)
     * В реальном Twofish здесь применяются S-блоки и MDS матрица
     */
    private static int h(int x, int[] S, int k) {
        int y = x;
        for (int i = 0; i < 4; i++) {
            int b = (y >>> (i * 8)) & 0xFF;
            // простой substitute через S-блок
            b = S[(b + k) % S.length];
            y = (y & ~(0xFF << (i * 8))) | (b << (i * 8));
        }
        return y;
    }
}