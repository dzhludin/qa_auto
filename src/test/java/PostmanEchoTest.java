import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;
import org.testng.annotations.Test;

public class PostmanEchoTest {

    @Test
    public void testGetRequest() {
        given()
                .baseUri("https://postman-echo.com")
                .queryParam("foo1", "bar1")
                .queryParam("foo2", "bar2")
                .when()
                .get("/get")
                .then()
                .statusCode(200)
                .body("args.foo1", equalTo("bar1"))
                .body("args.foo2", equalTo("bar2"))
                .body("url", equalTo("https://postman-echo.com/get?foo1=bar1&foo2=bar2"));
    }

    @Test
    public void testPostRawText() {
        String textBody = "{\n    \"test\": \"value\"\n}";

        given()
                .baseUri("https://postman-echo.com")
                .contentType("text/plain; charset=UTF-8")
                .body(textBody)
                .when()
                .post("/post")
                .then()
                .statusCode(200)
                .body("data", equalTo(textBody))
                .body("url", equalTo("https://postman-echo.com/post"));
    }

    @Test
    public void testPostFormData() {
        given()
                .baseUri("https://postman-echo.com")
                .contentType("application/x-www-form-urlencoded; charset=UTF-8")
                .formParam("foo1", "bar1")
                .formParam("foo2", "bar2")
                .when()
                .post("/post")
                .then()
                .statusCode(200)
                .body("form.foo1", equalTo("bar1"))
                .body("form.foo2", equalTo("bar2"))
                .body("url", equalTo("https://postman-echo.com/post"));
    }

    @Test
    public void testPutRequest() {

        String body = "{ \"foo1\": \"bar1\", \"foo2\": \"bar2\" }";

        given()
                .baseUri("https://postman-echo.com")
                .contentType("application/json")
                .body(body)
                .when()
                .put("/put")
                .then()
                .statusCode(200)
                .body("data.foo1", equalTo("bar1"))
                .body("data.foo2", equalTo("bar2"))
                .body("url", equalTo("https://postman-echo.com/put"));
    }

    @Test
    public void testPatchRequest() {

        String body = "{ \"foo1\": \"bar1\", \"foo2\": \"bar2\" }";

        given()
                .baseUri("https://postman-echo.com")
                .contentType("application/json")
                .body(body)
                .when()
                .patch("/patch")
                .then()
                .statusCode(200)
                .body("data.foo1", equalTo("bar1"))
                .body("data.foo2", equalTo("bar2"))
                .body("url", equalTo("https://postman-echo.com/patch"));
    }

    @Test
    public void testDeleteRequest() {

        String body = "{ \"foo1\": \"bar1\", \"foo2\": \"bar2\" }";

        given()
                .baseUri("https://postman-echo.com")
                .contentType("application/json")
                .body(body)
                .when()
                .delete("/delete")
                .then()
                .statusCode(200)
                .body("data.foo1", equalTo("bar1"))
                .body("data.foo2", equalTo("bar2"))
                .body("url", equalTo("https://postman-echo.com/delete"));
    }
}