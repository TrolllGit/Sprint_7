import io.qameta.allure.Description;
import io.qameta.allure.junit4.DisplayName;
import org.junit.Test;
import org.junit.After;
import org.example.CourierApi;
import org.example.Courier;
import org.example.CourierAuth;

import java.util.UUID;

import static org.apache.http.HttpStatus.SC_BAD_REQUEST;
import static org.apache.http.HttpStatus.SC_NOT_FOUND;
import static org.apache.http.HttpStatus.SC_OK;
import static org.hamcrest.Matchers.notNullValue;

public class CourierLoginTests {

    private final CourierApi courierApi = new CourierApi();
    private int courierId;

    @After
    public void tearDown(){
        if (courierId != 0){
            courierApi.deleteCourier(courierId);
        }
    }

    @Test
    @DisplayName("Курьер может войти в систему")
    @Description("Проверка, что курьер усешно авторизовался")
    public void courierCanLogin() {
        Courier courier = createCourier();
        courierApi.createCourier(courier).then().statusCode(201);

        courierId = courierApi.loginCourier(new CourierAuth(courier.getLogin(), courier.getPassword()))
                .then()
                .statusCode(SC_OK)
                .extract()
                .path("id");
    }

    @Test
    @DisplayName("Курьер не может войти без логина")
    @Description("Проверка валидации обязательного поля login при авторизации")
    public void courierCannotLoginWithoutLogin() {
        Courier courier = createCourier();
        courierApi.createCourier(courier).then().statusCode(201);

        courierApi.loginCourier(new CourierAuth(null, courier.getPassword()))
                .then()
                .statusCode(SC_BAD_REQUEST)
                .body("message", notNullValue());

        courierId = courierApi.loginCourier(new CourierAuth(courier.getLogin(), courier.getPassword()))
                .then()
                .statusCode(SC_OK)
                .extract()
                .path("id");
    }

    //Ожидается 400,а выдает ошибку 504, нужно заводить багрепот
    @Test
    @DisplayName("Курьер не может войти без пароля")
    @Description("Проверка валидации обязательного поля password при авторизации")
    public void courierCannotBeLoginWithoutPassword() {
        Courier courier = createCourier();
        courierApi.createCourier(courier).then().statusCode(201);

        courierApi.loginCourier(new CourierAuth(courier.getLogin(), null))
                .then()
                .statusCode(SC_BAD_REQUEST)
                .body("message", notNullValue());

        courierId = courierApi.loginCourier(new CourierAuth(courier.getLogin(), courier.getPassword()))
                .then()
                .statusCode(SC_OK)
                .extract()
                .path("id");
    }

    @Test
    @DisplayName("Курьер не может войти с неверным паролем")
    @Description("Проверка, что при неверном пароле возвращается ошибка авторизации")
    public void courierCannotBeLoginWithWrongPassword() {
        Courier courier = createCourier();
        courierApi.createCourier(courier).then().statusCode(201);

        courierApi.loginCourier(new CourierAuth(courier.getLogin(), courier.getPassword() + "_wrong"))
                .then()
                .statusCode(SC_NOT_FOUND)
                .body("message", notNullValue());

        courierId = courierApi.loginCourier(new CourierAuth(courier.getLogin(), courier.getPassword()))
                .then()
                .statusCode(SC_OK)
                .extract()
                .path("id");
    }


    @Test
    @DisplayName("Несуществующий курьер не может войти")
    @Description("Проверка, что авторизация несуществующего курьера возвращает ошибку")
    public void nonExistingCourierCannotLogin() {
        Courier fakeCourier = createCourier();

        courierApi.loginCourier(new CourierAuth(fakeCourier.getLogin(), fakeCourier.getPassword()))
                .then()
                .statusCode(SC_NOT_FOUND)
                .body("message", notNullValue());
    }

        private Courier createCourier() {
            String suffix = UUID.randomUUID().toString().substring(0, 8);
            return new Courier("login_" + suffix, "password_" + suffix, "name_" + suffix);
        }
    }


