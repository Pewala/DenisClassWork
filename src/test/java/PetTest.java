import io.restassured.http.ContentType;
import org.example.model.pet.CategoryModel;
import org.example.model.pet.CreatePetRequestModel;
import org.example.model.pet.TagModel;
import org.testng.annotations.Test;
import io.restassured.response.Response;

import java.util.List;

import static io.restassured.RestAssured.given;


public class PetTest {

    @Test
    public void createTest() {

        CreatePetRequestModel createPetRequestModel = new CreatePetRequestModel();

        createPetRequestModel.setId(5645);
        createPetRequestModel.setName("Bob");
        createPetRequestModel.setStatus("available");
        createPetRequestModel.setPhotoUrls(List.of("asdadadas"));

        CategoryModel categoryModel = new CategoryModel();
        categoryModel.setId(1);
        categoryModel.setName("dog");

        createPetRequestModel.setCategory(categoryModel);

        TagModel tagModel = new TagModel();
        tagModel.setId(1);
        tagModel.setName("corgi");

        createPetRequestModel.setTags(List.of(tagModel));






        Response response = given()
                .when()
                .contentType(ContentType.JSON)
                .body(createPetRequestModel)
                .log().all()
                .post( "https://petstore.swagger.io/v2/pet")
                .then()
                .statusCode(200).extract().response();
    }


}
