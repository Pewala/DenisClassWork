
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.example.model.pet.UserModel;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;

public class UserApiTest {

    private static final String BASE_URL = "https://petstore.swagger.io/v2";

    @Test
    public void createUser() {
        UserModel user = new UserModel();
        user.setId(1001);
        user.setUsername("testuser123");
        user.setFirstName("Test");
        user.setLastName("User");
        user.setEmail("test@example.com");
        user.setPassword("password123");
        user.setPhone("1234567890");

        given()
                .contentType(ContentType.JSON)
                .body(user)
                .when()
                .post(BASE_URL + "/user")
                .then()
                .statusCode(200);
    }

    @Test(dependsOnMethods = "createUser")
    public void getUserByUsername() {
        given()
                .pathParam("username", "testuser123")
                .when()
                .get(BASE_URL + "/user/{username}")
                .then()
                .statusCode(200);
    }

    @Test(dependsOnMethods = "getUserByUsername")
    public void loginUser() {
        Response response = given()
                .queryParam("username", "testuser123")
                .queryParam("password", "password123")
                .when()
                .get(BASE_URL + "/user/login")
                .then()
                .statusCode(200)
                .extract().response();

        // можно проверить наличие сессии или токена
    }

    @Test
    public void logoutUser() {
        given()
                .when()
                .get(BASE_URL + "/user/logout")
                .then()
                .statusCode(200);
    }

    @Test(dependsOnMethods = "getUserByUsername")
    public void updateUser() {
        UserModel user = new UserModel();
        user.setId(1001);
        user.setUsername("testuser123");
        user.setFirstName("Updated");
        user.setLastName("Name");
        user.setEmail("updated@example.com");
        user.setPassword("newpass");
        user.setPhone("0987654321");

        given()
                .pathParam("username", "testuser123")
                .contentType(ContentType.JSON)
                .body(user)
                .when()
                .put(BASE_URL + "/user/{username}")
                .then()
                .statusCode(200);
    }

    @Test(dependsOnMethods = "updateUser")
    public void deleteUser() {
        given()
                .pathParam("username", "testuser123")
                .when()
                .delete(BASE_URL + "/user/{username}")
                .then()
                .statusCode(200);
    }

    @Test
    public void createUsersWithList() {
        UserModel user1 = new UserModel();
        user1.setId(2001);
        user1.setUsername("listuser1");
        user1.setEmail("list1@example.com");

        UserModel user2 = new UserModel();
        user2.setId(2002);
        user2.setUsername("listuser2");
        user2.setEmail("list2@example.com");

        given()
                .contentType(ContentType.JSON)
                .body(new UserModel[]{user1, user2})
                .when()
                .post(BASE_URL + "/user/createWithList")
                .then()
                .statusCode(200);
    }
}