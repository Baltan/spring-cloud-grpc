package com.baltan.demo.consumer;

import com.baltan.demo.grpc.GreeterServiceGrpc;
import com.baltan.demo.grpc.HelloReply;
import com.baltan.demo.grpc.HelloRequest;
import net.devh.boot.grpc.client.inject.GrpcClient;
import org.springframework.stereotype.Service;

@Service
public class GreeterClient {

    @GrpcClient("grpc-provider")
    private GreeterServiceGrpc.GreeterServiceBlockingStub greeterStub;

    public HelloReply sayHello(String name) {
        return greeterStub.sayHello(HelloRequest.newBuilder().setName(name).build());
    }
}
