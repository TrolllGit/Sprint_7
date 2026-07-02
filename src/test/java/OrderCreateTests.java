import io.qameta.allure.Description;
import io.qameta.allure.junit4.DisplayName;
import org.example.CreateOrderRequest;
import org.example.OrderApi;
import org.junit.After;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;


import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;
import java.util.Collections;
import java.util.Collection;
import java.util.UUID;

import static org.apache.http.HttpStatus.SC_CREATED;
import static org.hamcrest.Matchers.notNullValue;

@RunWith(Parameterized.class)
public class OrderCreateTests {
    public final OrderApi orderApi = new OrderApi();
    private final List<String> color;
    private int track;

    public OrderCreateTests(List<String> color){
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

    @After
    public void tearDown(){
        if (track != 0){
            orderApi.cancelOrder(track);
        }
    }


    @Test
    @DisplayName("Можно создать заказ")
    @Description("Проверка, что заказ успешно создан для всех вариантов цветов")
    public void orderCanBeCreated() {
        track = orderApi.createOrder(createOrder())
                .then()
                .statusCode(SC_CREATED)
                .body("track", notNullValue())
                .extract()
                .path("track");
    }

    private CreateOrderRequest createOrder() {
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
