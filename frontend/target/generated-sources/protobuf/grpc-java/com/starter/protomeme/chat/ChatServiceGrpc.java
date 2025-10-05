package com.starter.protomeme.chat;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.72.0)",
    comments = "Source: city_score.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class ChatServiceGrpc {

  private ChatServiceGrpc() {}

  public static final java.lang.String SERVICE_NAME = "chat.ChatService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<com.starter.protomeme.chat.SessionRequest,
      com.starter.protomeme.chat.SessionResponse> getMakeSessionMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "makeSession",
      requestType = com.starter.protomeme.chat.SessionRequest.class,
      responseType = com.starter.protomeme.chat.SessionResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.SERVER_STREAMING)
  public static io.grpc.MethodDescriptor<com.starter.protomeme.chat.SessionRequest,
      com.starter.protomeme.chat.SessionResponse> getMakeSessionMethod() {
    io.grpc.MethodDescriptor<com.starter.protomeme.chat.SessionRequest, com.starter.protomeme.chat.SessionResponse> getMakeSessionMethod;
    if ((getMakeSessionMethod = ChatServiceGrpc.getMakeSessionMethod) == null) {
      synchronized (ChatServiceGrpc.class) {
        if ((getMakeSessionMethod = ChatServiceGrpc.getMakeSessionMethod) == null) {
          ChatServiceGrpc.getMakeSessionMethod = getMakeSessionMethod =
              io.grpc.MethodDescriptor.<com.starter.protomeme.chat.SessionRequest, com.starter.protomeme.chat.SessionResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.SERVER_STREAMING)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "makeSession"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.starter.protomeme.chat.SessionRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.starter.protomeme.chat.SessionResponse.getDefaultInstance()))
              .setSchemaDescriptor(new ChatServiceMethodDescriptorSupplier("makeSession"))
              .build();
        }
      }
    }
    return getMakeSessionMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.starter.protomeme.chat.ChatMessage,
      com.starter.protomeme.chat.ChatMessage> getChatStreamMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ChatStream",
      requestType = com.starter.protomeme.chat.ChatMessage.class,
      responseType = com.starter.protomeme.chat.ChatMessage.class,
      methodType = io.grpc.MethodDescriptor.MethodType.BIDI_STREAMING)
  public static io.grpc.MethodDescriptor<com.starter.protomeme.chat.ChatMessage,
      com.starter.protomeme.chat.ChatMessage> getChatStreamMethod() {
    io.grpc.MethodDescriptor<com.starter.protomeme.chat.ChatMessage, com.starter.protomeme.chat.ChatMessage> getChatStreamMethod;
    if ((getChatStreamMethod = ChatServiceGrpc.getChatStreamMethod) == null) {
      synchronized (ChatServiceGrpc.class) {
        if ((getChatStreamMethod = ChatServiceGrpc.getChatStreamMethod) == null) {
          ChatServiceGrpc.getChatStreamMethod = getChatStreamMethod =
              io.grpc.MethodDescriptor.<com.starter.protomeme.chat.ChatMessage, com.starter.protomeme.chat.ChatMessage>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.BIDI_STREAMING)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ChatStream"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.starter.protomeme.chat.ChatMessage.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.starter.protomeme.chat.ChatMessage.getDefaultInstance()))
              .setSchemaDescriptor(new ChatServiceMethodDescriptorSupplier("ChatStream"))
              .build();
        }
      }
    }
    return getChatStreamMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.starter.protomeme.chat.SessionListenerRequest,
      com.starter.protomeme.chat.SessionRequest> getSessionListenerMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "sessionListener",
      requestType = com.starter.protomeme.chat.SessionListenerRequest.class,
      responseType = com.starter.protomeme.chat.SessionRequest.class,
      methodType = io.grpc.MethodDescriptor.MethodType.SERVER_STREAMING)
  public static io.grpc.MethodDescriptor<com.starter.protomeme.chat.SessionListenerRequest,
      com.starter.protomeme.chat.SessionRequest> getSessionListenerMethod() {
    io.grpc.MethodDescriptor<com.starter.protomeme.chat.SessionListenerRequest, com.starter.protomeme.chat.SessionRequest> getSessionListenerMethod;
    if ((getSessionListenerMethod = ChatServiceGrpc.getSessionListenerMethod) == null) {
      synchronized (ChatServiceGrpc.class) {
        if ((getSessionListenerMethod = ChatServiceGrpc.getSessionListenerMethod) == null) {
          ChatServiceGrpc.getSessionListenerMethod = getSessionListenerMethod =
              io.grpc.MethodDescriptor.<com.starter.protomeme.chat.SessionListenerRequest, com.starter.protomeme.chat.SessionRequest>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.SERVER_STREAMING)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "sessionListener"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.starter.protomeme.chat.SessionListenerRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.starter.protomeme.chat.SessionRequest.getDefaultInstance()))
              .setSchemaDescriptor(new ChatServiceMethodDescriptorSupplier("sessionListener"))
              .build();
        }
      }
    }
    return getSessionListenerMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.starter.protomeme.chat.SessionResponse,
      com.starter.protomeme.chat.SessionResponse> getSessionCreatedMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "sessionCreated",
      requestType = com.starter.protomeme.chat.SessionResponse.class,
      responseType = com.starter.protomeme.chat.SessionResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.starter.protomeme.chat.SessionResponse,
      com.starter.protomeme.chat.SessionResponse> getSessionCreatedMethod() {
    io.grpc.MethodDescriptor<com.starter.protomeme.chat.SessionResponse, com.starter.protomeme.chat.SessionResponse> getSessionCreatedMethod;
    if ((getSessionCreatedMethod = ChatServiceGrpc.getSessionCreatedMethod) == null) {
      synchronized (ChatServiceGrpc.class) {
        if ((getSessionCreatedMethod = ChatServiceGrpc.getSessionCreatedMethod) == null) {
          ChatServiceGrpc.getSessionCreatedMethod = getSessionCreatedMethod =
              io.grpc.MethodDescriptor.<com.starter.protomeme.chat.SessionResponse, com.starter.protomeme.chat.SessionResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "sessionCreated"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.starter.protomeme.chat.SessionResponse.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.starter.protomeme.chat.SessionResponse.getDefaultInstance()))
              .setSchemaDescriptor(new ChatServiceMethodDescriptorSupplier("sessionCreated"))
              .build();
        }
      }
    }
    return getSessionCreatedMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.starter.protomeme.chat.GetSessionsRequest,
      com.starter.protomeme.chat.ChatMessage> getGetSessionMessagesMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "getSessionMessages",
      requestType = com.starter.protomeme.chat.GetSessionsRequest.class,
      responseType = com.starter.protomeme.chat.ChatMessage.class,
      methodType = io.grpc.MethodDescriptor.MethodType.SERVER_STREAMING)
  public static io.grpc.MethodDescriptor<com.starter.protomeme.chat.GetSessionsRequest,
      com.starter.protomeme.chat.ChatMessage> getGetSessionMessagesMethod() {
    io.grpc.MethodDescriptor<com.starter.protomeme.chat.GetSessionsRequest, com.starter.protomeme.chat.ChatMessage> getGetSessionMessagesMethod;
    if ((getGetSessionMessagesMethod = ChatServiceGrpc.getGetSessionMessagesMethod) == null) {
      synchronized (ChatServiceGrpc.class) {
        if ((getGetSessionMessagesMethod = ChatServiceGrpc.getGetSessionMessagesMethod) == null) {
          ChatServiceGrpc.getGetSessionMessagesMethod = getGetSessionMessagesMethod =
              io.grpc.MethodDescriptor.<com.starter.protomeme.chat.GetSessionsRequest, com.starter.protomeme.chat.ChatMessage>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.SERVER_STREAMING)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "getSessionMessages"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.starter.protomeme.chat.GetSessionsRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.starter.protomeme.chat.ChatMessage.getDefaultInstance()))
              .setSchemaDescriptor(new ChatServiceMethodDescriptorSupplier("getSessionMessages"))
              .build();
        }
      }
    }
    return getGetSessionMessagesMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.starter.protomeme.chat.CloseSessionRequest,
      com.starter.protomeme.chat.CloseSessionRequest> getCloseSessionMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "closeSession",
      requestType = com.starter.protomeme.chat.CloseSessionRequest.class,
      responseType = com.starter.protomeme.chat.CloseSessionRequest.class,
      methodType = io.grpc.MethodDescriptor.MethodType.SERVER_STREAMING)
  public static io.grpc.MethodDescriptor<com.starter.protomeme.chat.CloseSessionRequest,
      com.starter.protomeme.chat.CloseSessionRequest> getCloseSessionMethod() {
    io.grpc.MethodDescriptor<com.starter.protomeme.chat.CloseSessionRequest, com.starter.protomeme.chat.CloseSessionRequest> getCloseSessionMethod;
    if ((getCloseSessionMethod = ChatServiceGrpc.getCloseSessionMethod) == null) {
      synchronized (ChatServiceGrpc.class) {
        if ((getCloseSessionMethod = ChatServiceGrpc.getCloseSessionMethod) == null) {
          ChatServiceGrpc.getCloseSessionMethod = getCloseSessionMethod =
              io.grpc.MethodDescriptor.<com.starter.protomeme.chat.CloseSessionRequest, com.starter.protomeme.chat.CloseSessionRequest>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.SERVER_STREAMING)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "closeSession"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.starter.protomeme.chat.CloseSessionRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.starter.protomeme.chat.CloseSessionRequest.getDefaultInstance()))
              .setSchemaDescriptor(new ChatServiceMethodDescriptorSupplier("closeSession"))
              .build();
        }
      }
    }
    return getCloseSessionMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static ChatServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<ChatServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<ChatServiceStub>() {
        @java.lang.Override
        public ChatServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new ChatServiceStub(channel, callOptions);
        }
      };
    return ChatServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports all types of calls on the service
   */
  public static ChatServiceBlockingV2Stub newBlockingV2Stub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<ChatServiceBlockingV2Stub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<ChatServiceBlockingV2Stub>() {
        @java.lang.Override
        public ChatServiceBlockingV2Stub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new ChatServiceBlockingV2Stub(channel, callOptions);
        }
      };
    return ChatServiceBlockingV2Stub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static ChatServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<ChatServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<ChatServiceBlockingStub>() {
        @java.lang.Override
        public ChatServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new ChatServiceBlockingStub(channel, callOptions);
        }
      };
    return ChatServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static ChatServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<ChatServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<ChatServiceFutureStub>() {
        @java.lang.Override
        public ChatServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new ChatServiceFutureStub(channel, callOptions);
        }
      };
    return ChatServiceFutureStub.newStub(factory, channel);
  }

  /**
   */
  public interface AsyncService {

    /**
     */
    default void makeSession(com.starter.protomeme.chat.SessionRequest request,
        io.grpc.stub.StreamObserver<com.starter.protomeme.chat.SessionResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getMakeSessionMethod(), responseObserver);
    }

    /**
     */
    default io.grpc.stub.StreamObserver<com.starter.protomeme.chat.ChatMessage> chatStream(
        io.grpc.stub.StreamObserver<com.starter.protomeme.chat.ChatMessage> responseObserver) {
      return io.grpc.stub.ServerCalls.asyncUnimplementedStreamingCall(getChatStreamMethod(), responseObserver);
    }

    /**
     */
    default void sessionListener(com.starter.protomeme.chat.SessionListenerRequest request,
        io.grpc.stub.StreamObserver<com.starter.protomeme.chat.SessionRequest> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getSessionListenerMethod(), responseObserver);
    }

    /**
     */
    default void sessionCreated(com.starter.protomeme.chat.SessionResponse request,
        io.grpc.stub.StreamObserver<com.starter.protomeme.chat.SessionResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getSessionCreatedMethod(), responseObserver);
    }

    /**
     */
    default void getSessionMessages(com.starter.protomeme.chat.GetSessionsRequest request,
        io.grpc.stub.StreamObserver<com.starter.protomeme.chat.ChatMessage> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetSessionMessagesMethod(), responseObserver);
    }

    /**
     */
    default void closeSession(com.starter.protomeme.chat.CloseSessionRequest request,
        io.grpc.stub.StreamObserver<com.starter.protomeme.chat.CloseSessionRequest> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getCloseSessionMethod(), responseObserver);
    }
  }

  /**
   * Base class for the server implementation of the service ChatService.
   */
  public static abstract class ChatServiceImplBase
      implements io.grpc.BindableService, AsyncService {

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return ChatServiceGrpc.bindService(this);
    }
  }

  /**
   * A stub to allow clients to do asynchronous rpc calls to service ChatService.
   */
  public static final class ChatServiceStub
      extends io.grpc.stub.AbstractAsyncStub<ChatServiceStub> {
    private ChatServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected ChatServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new ChatServiceStub(channel, callOptions);
    }

    /**
     */
    public void makeSession(com.starter.protomeme.chat.SessionRequest request,
        io.grpc.stub.StreamObserver<com.starter.protomeme.chat.SessionResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncServerStreamingCall(
          getChannel().newCall(getMakeSessionMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public io.grpc.stub.StreamObserver<com.starter.protomeme.chat.ChatMessage> chatStream(
        io.grpc.stub.StreamObserver<com.starter.protomeme.chat.ChatMessage> responseObserver) {
      return io.grpc.stub.ClientCalls.asyncBidiStreamingCall(
          getChannel().newCall(getChatStreamMethod(), getCallOptions()), responseObserver);
    }

    /**
     */
    public void sessionListener(com.starter.protomeme.chat.SessionListenerRequest request,
        io.grpc.stub.StreamObserver<com.starter.protomeme.chat.SessionRequest> responseObserver) {
      io.grpc.stub.ClientCalls.asyncServerStreamingCall(
          getChannel().newCall(getSessionListenerMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void sessionCreated(com.starter.protomeme.chat.SessionResponse request,
        io.grpc.stub.StreamObserver<com.starter.protomeme.chat.SessionResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getSessionCreatedMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void getSessionMessages(com.starter.protomeme.chat.GetSessionsRequest request,
        io.grpc.stub.StreamObserver<com.starter.protomeme.chat.ChatMessage> responseObserver) {
      io.grpc.stub.ClientCalls.asyncServerStreamingCall(
          getChannel().newCall(getGetSessionMessagesMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void closeSession(com.starter.protomeme.chat.CloseSessionRequest request,
        io.grpc.stub.StreamObserver<com.starter.protomeme.chat.CloseSessionRequest> responseObserver) {
      io.grpc.stub.ClientCalls.asyncServerStreamingCall(
          getChannel().newCall(getCloseSessionMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   * A stub to allow clients to do synchronous rpc calls to service ChatService.
   */
  public static final class ChatServiceBlockingV2Stub
      extends io.grpc.stub.AbstractBlockingStub<ChatServiceBlockingV2Stub> {
    private ChatServiceBlockingV2Stub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected ChatServiceBlockingV2Stub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new ChatServiceBlockingV2Stub(channel, callOptions);
    }

    /**
     */
    @io.grpc.ExperimentalApi("https://github.com/grpc/grpc-java/issues/10918")
    public io.grpc.stub.BlockingClientCall<?, com.starter.protomeme.chat.SessionResponse>
        makeSession(com.starter.protomeme.chat.SessionRequest request) {
      return io.grpc.stub.ClientCalls.blockingV2ServerStreamingCall(
          getChannel(), getMakeSessionMethod(), getCallOptions(), request);
    }

    /**
     */
    @io.grpc.ExperimentalApi("https://github.com/grpc/grpc-java/issues/10918")
    public io.grpc.stub.BlockingClientCall<com.starter.protomeme.chat.ChatMessage, com.starter.protomeme.chat.ChatMessage>
        chatStream() {
      return io.grpc.stub.ClientCalls.blockingBidiStreamingCall(
          getChannel(), getChatStreamMethod(), getCallOptions());
    }

    /**
     */
    @io.grpc.ExperimentalApi("https://github.com/grpc/grpc-java/issues/10918")
    public io.grpc.stub.BlockingClientCall<?, com.starter.protomeme.chat.SessionRequest>
        sessionListener(com.starter.protomeme.chat.SessionListenerRequest request) {
      return io.grpc.stub.ClientCalls.blockingV2ServerStreamingCall(
          getChannel(), getSessionListenerMethod(), getCallOptions(), request);
    }

    /**
     */
    public com.starter.protomeme.chat.SessionResponse sessionCreated(com.starter.protomeme.chat.SessionResponse request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getSessionCreatedMethod(), getCallOptions(), request);
    }

    /**
     */
    @io.grpc.ExperimentalApi("https://github.com/grpc/grpc-java/issues/10918")
    public io.grpc.stub.BlockingClientCall<?, com.starter.protomeme.chat.ChatMessage>
        getSessionMessages(com.starter.protomeme.chat.GetSessionsRequest request) {
      return io.grpc.stub.ClientCalls.blockingV2ServerStreamingCall(
          getChannel(), getGetSessionMessagesMethod(), getCallOptions(), request);
    }

    /**
     */
    @io.grpc.ExperimentalApi("https://github.com/grpc/grpc-java/issues/10918")
    public io.grpc.stub.BlockingClientCall<?, com.starter.protomeme.chat.CloseSessionRequest>
        closeSession(com.starter.protomeme.chat.CloseSessionRequest request) {
      return io.grpc.stub.ClientCalls.blockingV2ServerStreamingCall(
          getChannel(), getCloseSessionMethod(), getCallOptions(), request);
    }
  }

  /**
   * A stub to allow clients to do limited synchronous rpc calls to service ChatService.
   */
  public static final class ChatServiceBlockingStub
      extends io.grpc.stub.AbstractBlockingStub<ChatServiceBlockingStub> {
    private ChatServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected ChatServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new ChatServiceBlockingStub(channel, callOptions);
    }

    /**
     */
    public java.util.Iterator<com.starter.protomeme.chat.SessionResponse> makeSession(
        com.starter.protomeme.chat.SessionRequest request) {
      return io.grpc.stub.ClientCalls.blockingServerStreamingCall(
          getChannel(), getMakeSessionMethod(), getCallOptions(), request);
    }

    /**
     */
    public java.util.Iterator<com.starter.protomeme.chat.SessionRequest> sessionListener(
        com.starter.protomeme.chat.SessionListenerRequest request) {
      return io.grpc.stub.ClientCalls.blockingServerStreamingCall(
          getChannel(), getSessionListenerMethod(), getCallOptions(), request);
    }

    /**
     */
    public com.starter.protomeme.chat.SessionResponse sessionCreated(com.starter.protomeme.chat.SessionResponse request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getSessionCreatedMethod(), getCallOptions(), request);
    }

    /**
     */
    public java.util.Iterator<com.starter.protomeme.chat.ChatMessage> getSessionMessages(
        com.starter.protomeme.chat.GetSessionsRequest request) {
      return io.grpc.stub.ClientCalls.blockingServerStreamingCall(
          getChannel(), getGetSessionMessagesMethod(), getCallOptions(), request);
    }

    /**
     */
    public java.util.Iterator<com.starter.protomeme.chat.CloseSessionRequest> closeSession(
        com.starter.protomeme.chat.CloseSessionRequest request) {
      return io.grpc.stub.ClientCalls.blockingServerStreamingCall(
          getChannel(), getCloseSessionMethod(), getCallOptions(), request);
    }
  }

  /**
   * A stub to allow clients to do ListenableFuture-style rpc calls to service ChatService.
   */
  public static final class ChatServiceFutureStub
      extends io.grpc.stub.AbstractFutureStub<ChatServiceFutureStub> {
    private ChatServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected ChatServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new ChatServiceFutureStub(channel, callOptions);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.starter.protomeme.chat.SessionResponse> sessionCreated(
        com.starter.protomeme.chat.SessionResponse request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getSessionCreatedMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_MAKE_SESSION = 0;
  private static final int METHODID_SESSION_LISTENER = 1;
  private static final int METHODID_SESSION_CREATED = 2;
  private static final int METHODID_GET_SESSION_MESSAGES = 3;
  private static final int METHODID_CLOSE_SESSION = 4;
  private static final int METHODID_CHAT_STREAM = 5;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final AsyncService serviceImpl;
    private final int methodId;

    MethodHandlers(AsyncService serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_MAKE_SESSION:
          serviceImpl.makeSession((com.starter.protomeme.chat.SessionRequest) request,
              (io.grpc.stub.StreamObserver<com.starter.protomeme.chat.SessionResponse>) responseObserver);
          break;
        case METHODID_SESSION_LISTENER:
          serviceImpl.sessionListener((com.starter.protomeme.chat.SessionListenerRequest) request,
              (io.grpc.stub.StreamObserver<com.starter.protomeme.chat.SessionRequest>) responseObserver);
          break;
        case METHODID_SESSION_CREATED:
          serviceImpl.sessionCreated((com.starter.protomeme.chat.SessionResponse) request,
              (io.grpc.stub.StreamObserver<com.starter.protomeme.chat.SessionResponse>) responseObserver);
          break;
        case METHODID_GET_SESSION_MESSAGES:
          serviceImpl.getSessionMessages((com.starter.protomeme.chat.GetSessionsRequest) request,
              (io.grpc.stub.StreamObserver<com.starter.protomeme.chat.ChatMessage>) responseObserver);
          break;
        case METHODID_CLOSE_SESSION:
          serviceImpl.closeSession((com.starter.protomeme.chat.CloseSessionRequest) request,
              (io.grpc.stub.StreamObserver<com.starter.protomeme.chat.CloseSessionRequest>) responseObserver);
          break;
        default:
          throw new AssertionError();
      }
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public io.grpc.stub.StreamObserver<Req> invoke(
        io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_CHAT_STREAM:
          return (io.grpc.stub.StreamObserver<Req>) serviceImpl.chatStream(
              (io.grpc.stub.StreamObserver<com.starter.protomeme.chat.ChatMessage>) responseObserver);
        default:
          throw new AssertionError();
      }
    }
  }

  public static final io.grpc.ServerServiceDefinition bindService(AsyncService service) {
    return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
        .addMethod(
          getMakeSessionMethod(),
          io.grpc.stub.ServerCalls.asyncServerStreamingCall(
            new MethodHandlers<
              com.starter.protomeme.chat.SessionRequest,
              com.starter.protomeme.chat.SessionResponse>(
                service, METHODID_MAKE_SESSION)))
        .addMethod(
          getChatStreamMethod(),
          io.grpc.stub.ServerCalls.asyncBidiStreamingCall(
            new MethodHandlers<
              com.starter.protomeme.chat.ChatMessage,
              com.starter.protomeme.chat.ChatMessage>(
                service, METHODID_CHAT_STREAM)))
        .addMethod(
          getSessionListenerMethod(),
          io.grpc.stub.ServerCalls.asyncServerStreamingCall(
            new MethodHandlers<
              com.starter.protomeme.chat.SessionListenerRequest,
              com.starter.protomeme.chat.SessionRequest>(
                service, METHODID_SESSION_LISTENER)))
        .addMethod(
          getSessionCreatedMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              com.starter.protomeme.chat.SessionResponse,
              com.starter.protomeme.chat.SessionResponse>(
                service, METHODID_SESSION_CREATED)))
        .addMethod(
          getGetSessionMessagesMethod(),
          io.grpc.stub.ServerCalls.asyncServerStreamingCall(
            new MethodHandlers<
              com.starter.protomeme.chat.GetSessionsRequest,
              com.starter.protomeme.chat.ChatMessage>(
                service, METHODID_GET_SESSION_MESSAGES)))
        .addMethod(
          getCloseSessionMethod(),
          io.grpc.stub.ServerCalls.asyncServerStreamingCall(
            new MethodHandlers<
              com.starter.protomeme.chat.CloseSessionRequest,
              com.starter.protomeme.chat.CloseSessionRequest>(
                service, METHODID_CLOSE_SESSION)))
        .build();
  }

  private static abstract class ChatServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    ChatServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return com.starter.protomeme.chat.CityScore.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("ChatService");
    }
  }

  private static final class ChatServiceFileDescriptorSupplier
      extends ChatServiceBaseDescriptorSupplier {
    ChatServiceFileDescriptorSupplier() {}
  }

  private static final class ChatServiceMethodDescriptorSupplier
      extends ChatServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final java.lang.String methodName;

    ChatServiceMethodDescriptorSupplier(java.lang.String methodName) {
      this.methodName = methodName;
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.MethodDescriptor getMethodDescriptor() {
      return getServiceDescriptor().findMethodByName(methodName);
    }
  }

  private static volatile io.grpc.ServiceDescriptor serviceDescriptor;

  public static io.grpc.ServiceDescriptor getServiceDescriptor() {
    io.grpc.ServiceDescriptor result = serviceDescriptor;
    if (result == null) {
      synchronized (ChatServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new ChatServiceFileDescriptorSupplier())
              .addMethod(getMakeSessionMethod())
              .addMethod(getChatStreamMethod())
              .addMethod(getSessionListenerMethod())
              .addMethod(getSessionCreatedMethod())
              .addMethod(getGetSessionMessagesMethod())
              .addMethod(getCloseSessionMethod())
              .build();
        }
      }
    }
    return result;
  }
}
