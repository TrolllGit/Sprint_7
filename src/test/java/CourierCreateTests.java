import io.qameta.allure.Description;
import io.qameta.allure.junit4.DisplayName;

import org.junit.After;
import org.junit.Test;

import org.example.CourierApi;
import org.example.Courier;
import org.example.CourierAuth;


import java.util.UUID;

import static org.apache.http.HttpStatus.SC_BAD_REQUEST;
import static org.apache.http.HttpStatus.SC_CONFLICT;
import static org.apache.http.HttpStatus.SC_CREATED;
import static org.apache.http.HttpStatus.SC_OK;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.notNullValue;

public class CourierCreateTests {

    private final CourierApi courierApi = new CourierApi();
    private int courierId;
    private Courier courier;

    @After
    public void tearDown(){
        if (courier != null && courierId != 0) {
            courierId = courierApi.loginCourier(new CourierAuth(courier.getLogin(), courier.getPassword()))
                    .then()
                    .statusCode(SC_OK)
                    .extract()
                    .path("id");
        }
        if (courierId != 0){
            courierApi.deleteCourier(courierId);
        }
    }

    @Test
    @DisplayName("Можно создать курьера")
    @Description("Проверка, что курьер усешно создан")
    public void courierCanBeCreated() {
        Courier courier = createCourier();

        courierApi.createCourier(courier)
                .then()
                .statusCode(SC_CREATED)
                .body("ok", equalTo(true));

        courierId = courierApi.loginCourier(new CourierAuth(courier.getLogin(), courier.getPassword()))
                .then()
                .statusCode(SC_OK)
                .extract()
                .path("id");
    }

    @Test
    @DisplayName("Нельзя создать двух одинаковых курьеров")
    @Description("Проверка, что повторная регистрация с теми же данными невозможна")
    public void itIsImpossibleToCreateTwoIdenticalCouriers(){
        Courier courier = createCourier();

        courierApi.createCourier(courier)
                .then()
                .statusCode(SC_CREATED)
                .body("ok", equalTo(true));

        courierApi.createCourier(courier)
                .then()
                .statusCode(SC_CONFLICT)
                .body("message", notNullValue());

    }

    @Test
    @DisplayName("Нельзя создать курьера без логина")
    @Description("Проверка валидации обязательного поля login")
    public void courierCannotBeCreatedWithoutLogin(){
        Courier wrongCourier = new Courier(null, randomText(), randomText());

        courierApi.createCourier(wrongCourier)
                .then()
                .statusCode(SC_BAD_REQUEST)
                .body("message", notNullValue());
    }

    @Test
    @DisplayName("Нельзя создать курьера без пароля")
    @Description("Проверка валидации обязательного поля password")
    public void courierCannotBeCreatedWithoutPassword(){
        Courier wrongCourier = new Courier(randomText(),null, randomText());

        courierApi.createCourier(wrongCourier)
                .then()
                .statusCode(SC_BAD_REQUEST)
                .body("message", notNullValue());
    }


    private Courier createCourier() {
        String suffix = UUID.randomUUID().toString().substring(0, 8);
        return new Courier("login_" + suffix, "password_" + suffix, "name_" + suffix);
    }

    private String randomText(){
        return UUID.randomUUID().toString().substring(0, 8);
    }
}
