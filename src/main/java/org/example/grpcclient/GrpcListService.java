package org.example.grpcclient;


import io.grpc.ManagedChannel;
import io.grpc.ManagedChannelBuilder;
import list.DemoRequest;
import list.DemoResponse;
import list.ListServiceGrpc;
import org.springframework.stereotype.Service;

@Service
public class GrpcListService extends ListServiceGrpc.ListServiceImplBase {

    public DemoResponse getList(int id) {

        // Channel yaratish
        ManagedChannel channel = ManagedChannelBuilder
                .forAddress("localhost", 9090) // port raqamini serverga moslang
                .usePlaintext()
                .build();

        // Stub yaratish
        ListServiceGrpc.ListServiceBlockingStub stub = ListServiceGrpc.newBlockingStub(channel);

        // So‘rov yuborish
        DemoRequest request = DemoRequest.newBuilder()
                .setId(id)
                .build();

        DemoResponse response = stub.getList(request);

        channel.shutdown();

        System.out.println(response.getMessageList());

        return response;

    }

}
