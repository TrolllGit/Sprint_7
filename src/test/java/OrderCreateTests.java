import org.example.CreateOrderRequest;
import org.example.OrderApi;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;


import java.time.LocalDate;
import java.util.Arrays;
import java.util.Collections;
import java.util.Collection;
import java.util.UUID;

import static org.hamcrest.Matchers.notNullValue;

@RunWith(Parameterized.class)
public class OrderCreateTests {

    public final OrderApi orderApi = new OrderApi();
    private final java.util.List<String> color;

    public OrderCreateTests(java.util.List<String> color){
        this.color = color;
    }

    @Parameterized.Parameters
    public static Collection<Object[]> data(){
        return Arrays.asList(new Object[][]{
                {Collections.singletonList("BLACK")},
                {Collections.singletonList("GREY")},
                {Arrays.asList("BLACK", "GREY")},
                {null}
        });
    }

    @Test
    public void orderCanBeCreated() {
        orderApi.createOrder(createOrder(color))
                .then()
                .statusCode(201)
                .body("track", notNullValue());
    }

    private CreateOrderRequest createOrder(java.util.List<String> color) {
    String suffix = UUID.randomUUID().toString().substring(0, 8);
    return new CreateOrderRequest(
            "Ivan_" + suffix,
            "Ivanov_" + suffix,
            "Moscow, Street " + suffix,
            "1",
            "+79990000000",
            2,
            LocalDate.now().plusDays(1).toString(),
            "comment_" + suffix,
            color
    );
    }
}
