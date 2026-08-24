package stepDefinations;

import java.io.IOException;

import io.cucumber.java.Before;
import io.restassured.RestAssured;

public class Hooks {
	
	// Hooks in cucumber will help us to set pre conditions and post conditions for our cucumber scenarios

	@Before("@DeletePlace")
	public void beforeScenario() throws IOException {

		RestAssured.useRelaxedHTTPSValidation();

		// write a code that will give us place id
		// execute this code only when place id is null

		if (StepDefination.place_id == null) { // place_id is static variable so we are calling it using class name
			StepDefination sd = new StepDefination();
			sd.add_place_payload_with("Sachin", "French", "Asia");
			sd.user_calls_with_http_request("addPlaceAPI", "POST");
			sd.verify_place_id_created_maps_to_using("Sachin", "getPlaceAPI");
		}
	}

}
