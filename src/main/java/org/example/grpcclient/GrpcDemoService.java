package org.example.grpcclient;

import demo.DemoServiceGrpc;
import demo.HelloRequest;
import demo.HelloResponse;
import io.grpc.ManagedChannel;
import io.grpc.ManagedChannelBuilder;
import org.springframework.stereotype.Service;


@Service
public class GrpcDemoService extends DemoServiceGrpc.DemoServiceImplBase {

    public HelloResponse sayHello(String name) {

        // Channel yaratish
        ManagedChannel channel = ManagedChannelBuilder
                .forAddress("localhost", 9090) // port raqamini serverga moslang
                .usePlaintext()
                .build();

        // Stub yaratish
        DemoServiceGrpc.DemoServiceBlockingStub stub = DemoServiceGrpc.newBlockingStub(channel);

        // So‘rov yuborish
        HelloRequest request = HelloRequest.newBuilder()
                .setName(name)
                .build();

        HelloResponse response = stub.sayHello(request);

        channel.shutdown();

        return response;
    }

}
