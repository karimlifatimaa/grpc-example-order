package com.example.grpcexample.config;

import io.grpc.ServerInterceptor;
import net.devh.boot.grpc.server.interceptor.GrpcGlobalServerInterceptor;
import org.springframework.context.annotation.Configuration;

@Configuration
public class GrpcServerConfig {

    // gRPC server automatically configured by grpc-spring-boot-starter
    // This configuration class can be extended with custom interceptors if needed
    
    // Example: To add global interceptors, uncomment and customize:
    // @GrpcGlobalServerInterceptor
    // public ServerInterceptor logServerInterceptor() {
    //     return ServerInterceptors.intercept(new LogGrpcInterceptor());
    // }
}

