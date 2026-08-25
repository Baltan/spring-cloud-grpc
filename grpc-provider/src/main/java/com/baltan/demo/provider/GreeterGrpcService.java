package com.baltan.demo.provider;

import com.baltan.demo.grpc.GreeterServiceGrpc;
import com.baltan.demo.grpc.HelloReply;
import com.baltan.demo.grpc.HelloRequest;
import io.grpc.stub.StreamObserver;
import net.devh.boot.grpc.server.service.GrpcService;
import org.springframework.beans.factory.annotation.Value;

@GrpcService
public class GreeterGrpcService extends GreeterServiceGrpc.GreeterServiceImplBase {

    private final String applicationName;

    public GreeterGrpcService(@Value("${spring.application.name}") String applicationName) {
        this.applicationName = applicationName;
    }

    @Override
    public void sayHello(HelloRequest request, StreamObserver<HelloReply> responseObserver) {
        String name = request.getName().isBlank() ? "World" : request.getName();
        HelloReply reply = HelloReply.newBuilder()
                .setMessage("Hello, " + name + "!")
                .setServedBy(applicationName)
                .build();
        responseObserver.onNext(reply);
        responseObserver.onCompleted();
    }
}
