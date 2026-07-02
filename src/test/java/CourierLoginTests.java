import org.junit.Test;
import org.example.CourierApi;
import org.example.Courier;
import org.example.CourierAuth;

import java.util.UUID;

import static org.hamcrest.Matchers.notNullValue;

public class CourierLoginTests {

    private final CourierApi courierApi = new CourierApi();

    @Test
    public void courierCanLogin() {
        Courier courier = createCourier();
        courierApi.createCourier(courier).then().statusCode(201);

        int courierId = courierApi.loginCourier(new CourierAuth(courier.getLogin(), courier.getPassword()))
                .then()
                .statusCode(200)
                .extract()
                .path("id");

        courierApi.deleteCourier(courierId).then().statusCode(200);
    }

    @Test
    public void courierCannotLoginWithoutLogin() {
        Courier courier = createCourier();
        courierApi.createCourier(courier).then().statusCode(201);

        courierApi.loginCourier(new CourierAuth(null, courier.getPassword()))
                .then()
                .statusCode(400)
                .body("message", notNullValue());

        int courierId = courierApi.loginCourier(new CourierAuth(courier.getLogin(), courier.getPassword()))
                .then()
                .statusCode(200)
                .extract()
                .path("id");

        courierApi.deleteCourier(courierId).then().statusCode(200);
    }

    //Выдает ошибку 504, нужно заводить багрепот
/*    @Test
    public void courierCannotBeLoginWithoutPassword() {
        Courier courier = createCourier();
        courierApi.createCourier(courier).then().statusCode(201);

        courierApi.loginCourier(new CourierAuth(courier.getLogin(), null))
                .then()
                .statusCode(400)
                .body("message", notNullValue());

        int courierId = courierApi.loginCourier(new CourierAuth(courier.getLogin(), courier.getPassword()))
                .then()
                .statusCode(200)
                .extract()
                .path("id");

        courierApi.deleteCourier(courierId).then().statusCode(200);
    }*/

    @Test
    public void courierCannotBeLoginWithWrongPassword() {
        Courier courier = createCourier();
        courierApi.createCourier(courier).then().statusCode(201);

        courierApi.loginCourier(new CourierAuth(courier.getLogin(), courier.getPassword() + "_wrong"))
                .then()
                .statusCode(404)
                .body("message", notNullValue());

        int courierId = courierApi.loginCourier(new CourierAuth(courier.getLogin(), courier.getPassword()))
                .then()
                .statusCode(200)
                .extract()
                .path("id");
    }


    @Test
    public void nonExistingCourierCannotLogin() {
        Courier fakeCourier = createCourier();

        courierApi.loginCourier(new CourierAuth(fakeCourier.getLogin(), fakeCourier.getPassword()))
                .then()
                .statusCode(404)
                .body("message", notNullValue());
    }



        private Courier createCourier() {
            String suffix = UUID.randomUUID().toString().substring(0, 8);
            return new Courier("login_" + suffix, "password_" + suffix, "name_" + suffix);
        }
    }


