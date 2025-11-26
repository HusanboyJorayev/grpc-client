package org.example.grpcclient;


import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
//@RequiredArgsConstructor
@RequestMapping("/grpc")
public class GrpcClientController {
    private final GrpcDemoService grpcDemoService;
    private final GrpcListService grpcListService;

    public GrpcClientController(GrpcDemoService grpcDemoService, GrpcListService grpcListService) {
        this.grpcDemoService = grpcDemoService;
        this.grpcListService = grpcListService;
    }


    @GetMapping("/demo")
    public HelloResponseDTO demo() {
        try {

            var response = grpcDemoService.sayHello("HELLO HUSANBOY");

            System.out.println(response.getMessage());

            return new HelloResponseDTO(response.getMessage());

        } catch (Exception e) {
            return new HelloResponseDTO(e.getMessage());
        }
    }

    @GetMapping("/list")
    public Object list() {
        try {

            var response = grpcListService.getList(5);

            System.out.println(response.getMessageList());

            return response.getMessageList();

        } catch (Exception e) {
            return e.getLocalizedMessage();
        }
    }
}
