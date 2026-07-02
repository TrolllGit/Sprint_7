import io.qameta.allure.Description;
import io.qameta.allure.junit4.DisplayName;
import org.example.OrderApi;
import org.junit.Test;

import static org.apache.http.HttpStatus.SC_OK;
import static org.hamcrest.Matchers.notNullValue;

public class OrdersListTests {
    public final OrderApi orderApi = new OrderApi();

    @Test
    @DisplayName("Можно получить список заказов")
    @Description("Проверка, что эндпоинт списка заказов возвращает данные")
    public void orderListReturned() {
        orderApi.getOrders()
                .then()
                .statusCode(SC_OK)
                .body("orders", notNullValue());

    }
}