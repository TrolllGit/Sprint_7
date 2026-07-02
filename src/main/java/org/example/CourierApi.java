package org.example;

import io.qameta.allure.Step;
import io.restassured.response.Response;
import org.example.Courier;
import org.example.CourierAuth;

import static io.restassured.RestAssured.given;

public class CourierApi {
    private static final String BASE_URL = "https://qa-scooter.praktikum-services.ru";

    @Step("Создать курьера")
    public Response createCourier(Courier courier){
        return given()
                .baseUri(BASE_URL)
                .header("Content-Type", "application/json")
                .body(courier)
                .post("/api/v1/courier");
    }

    @Step("Логин курьера")
    public Response loginCourier(CourierAuth courierAuth){
        return given()
                .baseUri(BASE_URL)
                .header("Content-Type", "application/json")
                .body(courierAuth)
                .post("/api/v1/courier/login");
    }

    @Step("Удалить курьера")
    public Response deleteCourier(int id){
        return given()
                .baseUri(BASE_URL)
                .delete("/api/v1/courier/" + id);
    }
}
