import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.testng.annotations.Test;

import java.util.HashMap;
import java.util.Map;

import static io.restassured.RestAssured.given;

public class StoreApiTest {

    private static final String BASE_URL = "https://petstore.swagger.io/v2";

    @Test
    public void placeOrder() {
        Map<String, Object> order = new HashMap<>();
        order.put("id", 10);
        order.put("petId", 99999); // можно использовать реальный petId или любой
        order.put("quantity", 1);
        order.put("shipDate", "2025-11-12T10:00:00.000Z");
        order.put("status", "placed");
        order.put("complete", true);

        given()
                .contentType(ContentType.JSON)
                .body(order)
                .when()
                .post(BASE_URL + "/store/order")
                .then()
                .statusCode(200);
    }

    @Test(dependsOnMethods = "placeOrder")
    public void getOrderById() {
        given()
                .pathParam("orderId", 10)
                .when()
                .get(BASE_URL + "/store/order/{orderId}")
                .then()
                .statusCode(200);
    }

    @Test(dependsOnMethods = "getOrderById")
    public void deleteOrder() {
        given()
                .pathParam("orderId", 10)
                .when()
                .delete(BASE_URL + "/store/order/{orderId}")
                .then()
                .statusCode(200);
    }
}