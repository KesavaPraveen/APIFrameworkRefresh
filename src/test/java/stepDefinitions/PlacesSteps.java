package stepDefinitions;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.testng.Assert;
import pojo.ResponseAddPlace;
import resources.ApiResources;
import resources.TestDataBuild;
import resources.Utils;

import java.util.HashMap;
import java.util.Map;

public class PlacesSteps extends Utils {

    RequestSpecification requestSpecification;
    Response response;
    TestDataBuild testDataBuild = new TestDataBuild();
    static String place_id;

    @Given("the user sends Add Place Payload with {string} {string} {string} {string} {string}")
    public void theUserSendsAddPlacePayloadWith(String accuracy, String name, String phoneNumber,
                                                String address, String language) {
        requestSpecification = RestAssured.given().spec(requestSpecification())
                .body(testDataBuild.addPlaceRequestPayLoad(accuracy, name, phoneNumber
                        , address, language));
    }

    @When("the user calls the {string} with {string} Http Request")
    public void the_user_calls_the_with_http_request(String resource, String method) {
        ApiResources apiResources;
        try {
            apiResources = ApiResources.valueOf(resource);
        } catch (IllegalArgumentException e) {
            throw new RuntimeException("Invalid API resource name: " + resource);
        }
        if (method.equalsIgnoreCase("POST")) {
            response = requestSpecification.when().post(apiResources.getResource());
        } else if (method.equalsIgnoreCase(("GET"))) {
            response = requestSpecification.when().get(apiResources.getResource());
        } else if (method.equalsIgnoreCase("DELETE")) {
            response = requestSpecification.when().delete(apiResources.getResource());
        }
        System.out.println(apiResources.getResource());
    }

    @Then("the API call should be successfull with status code {int}")
    public void the_api_call_should_be_successfull_with_status_code(Integer code) {
        int actualValue=response.getStatusCode();
        Assert.assertEquals(actualValue, code.intValue());

    }

    @And("{string} in response body is {string}")
    public void inResponseBodyIs(String key, String expectedValue) {
        String actualValue=getJsonPath(response, key);
        Assert.assertEquals(actualValue, expectedValue);
    }


    @And("verify place_id is created maps to {string} using {string}")
    public void verifyPlace_idIsCreatedMapsToUsing(String expectedName, String resource) {
        place_id=getJsonPath(response,"place_id");
        requestSpecification=requestSpecification.given().spec(requestSpecification())
                .queryParam("place_id",place_id);
        the_user_calls_the_with_http_request(resource,"GET");

        String actualName=getJsonPath(response,"name");
        Assert.assertEquals(expectedName,actualName);
    }

    @Given("the user sends Delete Place Payload")
    public void theUserSendsDeletePlacePayload() {
        requestSpecification=RestAssured.given().spec(requestSpecification())
                .body(testDataBuild.deleteAddPlacePayload(place_id));
    }
}

