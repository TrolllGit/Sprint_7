import org.example.OrderApi;
import org.junit.Test;

import static org.hamcrest.Matchers.notNullValue;

public class OrdersListTests {

    public final OrderApi orderApi = new OrderApi();

    @Test
    public void orderListReturned(){
        orderApi.getOrders()
                .then()
                .statusCode(200)
                .body("orders", notNullValue());
    }
    }
