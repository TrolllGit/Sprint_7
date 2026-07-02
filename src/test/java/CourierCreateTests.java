
import org.junit.Test;
import org.example.CourierApi;
import org.example.Courier;
import org.example.CourierAuth;

import java.util.UUID;

import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.notNullValue;

public class CourierCreateTests {

    private final CourierApi courierApi = new CourierApi();

    @Test
    public void courierCanBeCreated() {
        Courier courier = createCourier();

        courierApi.createCourier(courier)
                .then()
                .statusCode(201)
                .body("ok", equalTo(true));

        int courierId = courierApi.loginCourier(new CourierAuth(courier.getLogin(), courier.getPassword()))
                .then()
                .statusCode(200)
                .extract()
                .path("id");

        courierApi.deleteCourier(courierId);

    }

    @Test
    public void itIsImpossibleToCreateTwoIdenticalCouriers(){
        Courier courier = createCourier();

        courierApi.createCourier(courier)
                .then()
                .statusCode(201)
                .body("ok", equalTo(true));

        courierApi.createCourier(courier)
                .then()
                .statusCode(409)
                .body("message", notNullValue());

        Integer courierId = courierApi.loginCourier(new CourierAuth(courier.getLogin(), courier.getPassword()))
                .then()
                .statusCode(200)
                .extract()
                .path("id");

        if (courierId != null) {
            courierApi.deleteCourier(courierId);
        }
    }

    @Test
    public void courierCannotBeCreatedWithoutLogin(){
        Courier wrongCourier = new Courier(null, randomText(), randomText());

        courierApi.createCourier(wrongCourier)
                .then()
                .statusCode(400)
                .body("message", notNullValue());
    }

    @Test
    public void courierCannotBeCreatedWithoutPassword(){
        Courier wrongCourier = new Courier(randomText(),null, randomText());

        courierApi.createCourier(wrongCourier)
                .then()
                .statusCode(400)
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
