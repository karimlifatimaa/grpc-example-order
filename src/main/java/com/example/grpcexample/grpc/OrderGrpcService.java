package com.example.grpcexample.grpc;

import com.example.grpcexample.dto.OrderRequest;
import com.example.grpcexample.exception.OrderNotFoundException;
import com.example.grpcexample.proto.*;
import com.example.grpcexample.service.OrderService;
import io.grpc.Status;
import io.grpc.stub.StreamObserver;
import lombok.RequiredArgsConstructor;
import net.devh.boot.grpc.server.service.GrpcService;

@GrpcService
@RequiredArgsConstructor
public class OrderGrpcService extends OrderServiceGrpc.OrderServiceImplBase {

    private final OrderService orderService;

    @Override
    public void createOrder(CreateOrderRequest request, StreamObserver<OrderResponse> responseObserver) {
        try {
            OrderRequest orderRequest = new OrderRequest();
            orderRequest.setProduct(request.getProduct());
            orderRequest.setPrice(request.getPrice());

            com.example.grpcexample.dto.OrderResponse orderResponse = orderService.createOrder(orderRequest);

            OrderResponse grpcResponse = OrderResponse.newBuilder()
                    .setId(orderResponse.getId())
                    .setProduct(orderResponse.getProduct())
                    .setPrice(orderResponse.getPrice())
                    .build();

            responseObserver.onNext(grpcResponse);
            responseObserver.onCompleted();
        } catch (Exception e) {
            responseObserver.onError(
                    Status.INTERNAL.withDescription("Failed to create order: " + e.getMessage())
                            .withCause(e)
                            .asRuntimeException()
            );
        }
    }

    @Override
    public void getOrderById(GetOrderByIdRequest request, StreamObserver<OrderResponse> responseObserver) {
        try {
            com.example.grpcexample.dto.OrderResponse orderResponse = orderService.getOrderById(request.getId());

            OrderResponse grpcResponse = OrderResponse.newBuilder()
                    .setId(orderResponse.getId())
                    .setProduct(orderResponse.getProduct())
                    .setPrice(orderResponse.getPrice())
                    .build();

            responseObserver.onNext(grpcResponse);
            responseObserver.onCompleted();
        } catch (OrderNotFoundException e) {
            responseObserver.onError(
                    Status.NOT_FOUND.withDescription(e.getMessage())
                            .asRuntimeException()
            );
        } catch (Exception e) {
            responseObserver.onError(
                    Status.INTERNAL.withDescription("Failed to get order: " + e.getMessage())
                            .withCause(e)
                            .asRuntimeException()
            );
        }
    }

    @Override
    public void getAllOrders(GetAllOrdersRequest request, StreamObserver<GetAllOrdersResponse> responseObserver) {
        try {
            java.util.List<com.example.grpcexample.dto.OrderResponse> orders = orderService.getAllOrders();

            GetAllOrdersResponse.Builder responseBuilder = GetAllOrdersResponse.newBuilder();
            for (com.example.grpcexample.dto.OrderResponse order : orders) {
                OrderResponse grpcOrder = OrderResponse.newBuilder()
                        .setId(order.getId())
                        .setProduct(order.getProduct())
                        .setPrice(order.getPrice())
                        .build();
                responseBuilder.addOrders(grpcOrder);
            }

            responseObserver.onNext(responseBuilder.build());
            responseObserver.onCompleted();
        } catch (Exception e) {
            responseObserver.onError(
                    Status.INTERNAL.withDescription("Failed to get all orders: " + e.getMessage())
                            .withCause(e)
                            .asRuntimeException()
            );
        }
    }

    @Override
    public void updateOrder(UpdateOrderRequest request, StreamObserver<OrderResponse> responseObserver) {
        try {
            OrderRequest orderRequest = new OrderRequest();
            orderRequest.setProduct(request.getProduct());
            orderRequest.setPrice(request.getPrice());

            com.example.grpcexample.dto.OrderResponse orderResponse = orderService.updateOrder(request.getId(), orderRequest);

            OrderResponse grpcResponse = OrderResponse.newBuilder()
                    .setId(orderResponse.getId())
                    .setProduct(orderResponse.getProduct())
                    .setPrice(orderResponse.getPrice())
                    .build();

            responseObserver.onNext(grpcResponse);
            responseObserver.onCompleted();
        } catch (OrderNotFoundException e) {
            responseObserver.onError(
                    Status.NOT_FOUND.withDescription(e.getMessage())
                            .asRuntimeException()
            );
        } catch (Exception e) {
            responseObserver.onError(
                    Status.INTERNAL.withDescription("Failed to update order: " + e.getMessage())
                            .withCause(e)
                            .asRuntimeException()
            );
        }
    }

    @Override
    public void deleteOrder(DeleteOrderRequest request, StreamObserver<DeleteOrderResponse> responseObserver) {
        try {
            orderService.deleteOrder(request.getId());

            DeleteOrderResponse response = DeleteOrderResponse.newBuilder()
                    .setSuccess(true)
                    .setMessage("Order deleted successfully")
                    .build();

            responseObserver.onNext(response);
            responseObserver.onCompleted();
        } catch (OrderNotFoundException e) {
            responseObserver.onError(
                    Status.NOT_FOUND.withDescription(e.getMessage())
                            .asRuntimeException()
            );
        } catch (Exception e) {
            responseObserver.onError(
                    Status.INTERNAL.withDescription("Failed to delete order: " + e.getMessage())
                            .withCause(e)
                            .asRuntimeException()
            );
        }
    }
}

