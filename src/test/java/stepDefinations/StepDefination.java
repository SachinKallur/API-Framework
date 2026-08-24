package stepDefinations;

import static io.restassured.RestAssured.given;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import static org.junit.Assert.*;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.RestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;
import pojo.AddPlace;
import pojo.Location1;
import resources.APIResources;
import resources.TestDataBuild;
import resources.Utils;

public class StepDefination extends Utils {

	RequestSpecification reqSpec;
	ResponseSpecification resSpec;
	Response response;
	static String place_id;

	TestDataBuild data = new TestDataBuild();

	@Given("Add Place Payload with {string} {string} {string}")
	public void add_place_payload_with(String name, String language, String address) throws IOException {

		// 🔓 Ignore SSL certificate validation (ONLY for dev/QA)
		RestAssured.useRelaxedHTTPSValidation();

		reqSpec = given().spec(requestSpecification()).body(data.addPlacePayload(name, language, address));
	}

	@When("user calls {string} with {string} http request")
	public void user_calls_with_http_request(String resource, String method) {

		// APIResources is a enum here and using valueOf method we can invoke the
		// Constructor of the enum
		APIResources resourceAPI = APIResources.valueOf(resource);
		System.out.println(resourceAPI.getResource());

		resSpec = new ResponseSpecBuilder().expectStatusCode(200).expectContentType(ContentType.JSON).build();

		if (method.equalsIgnoreCase("POST")) {
			response = reqSpec.when().post(resourceAPI.getResource());
		} else if (method.equalsIgnoreCase("GET")) {
			response = reqSpec.when().get(resourceAPI.getResource());
		} else if(method.equalsIgnoreCase("DELETE")) {
			response = reqSpec.when().delete(resourceAPI.getResource());
		}
	}

	@Then("the API call is success with status code {int}")
	public void the_api_call_is_success_with_status_code(Integer int1) {
		assertEquals(response.getStatusCode(), 200);

	}

	@Then("{string} in response body is {string}")
	public void in_response_body_is(String keyValue, String Expectedvalue) {

		assertEquals(getJsonPath(response, keyValue), Expectedvalue);
	}

	// Get Place
	@Then("verify place_ID created maps to {string} using {string}")
	public void verify_place_id_created_maps_to_using(String expectedName, String resource) throws IOException {
		// prepare request spec, we have already have a usable method of request spec
		place_id = getJsonPath(response, "place_id");
		reqSpec = given().spec(requestSpecification()).queryParam("place_id", place_id);
		user_calls_with_http_request(resource, "GET");
		String actualName = getJsonPath(response, "name");
		assertEquals(actualName, expectedName);
	}

	// for Delete Place
	@Given("Delete Place Payload")
	public void delete_place_payload() throws IOException {

		reqSpec = given().spec(requestSpecification()).body(data.deletePlacePayload(place_id));
	}

}
