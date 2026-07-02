package org.example;

import io.qameta.allure.Step;
import io.restassured.response.Response;

import static io.restassured.RestAssured.given;

public class OrderApi {
    private static final String BASE_URL = "https://qa-scooter.praktikum-services.ru";

    @Step("Создать заказ")
    public Response createOrder(CreateOrderRequest order){
        return given()
                .baseUri(BASE_URL)
                .header("Content-Type", "application/json")
                .body(order)
                .post("/api/v1/orders");
    }

    @Step("Отменить заказ")
    public Response cancelOrder(int track){
        return given()
                .baseUri(BASE_URL)
                .header("Content-Type", "application/json")
                .body("{\"track\":" + track + "}")
                .put("/api/v1/orders/cancel");
    }

    @Step("Получить список заказов")
    public Response getOrders(){
        return given()
                .baseUri(BASE_URL)
                .get("/api/v1/orders");
    }

}
