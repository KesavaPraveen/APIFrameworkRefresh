package resources;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.filter.log.LogDetail;
import io.restassured.filter.log.RequestLoggingFilter;
import io.restassured.filter.log.ResponseLoggingFilter;
import io.restassured.http.ContentType;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;

import java.io.*;
import java.util.Properties;

public class Utils {

    public static RequestSpecification requestSpecification;
    ResponseSpecification responseSpecification;
    public RequestSpecification requestSpecification()
    {
        if(requestSpecification==null) {
            PrintStream printStream = null;
            try {
                printStream = new PrintStream(new FileOutputStream("logging.txt"));
            } catch (FileNotFoundException e) {
                throw new RuntimeException(e);
            }
            requestSpecification =
                    new RequestSpecBuilder().setBaseUri(getPropValue("baseUrl"))
                            .setContentType(ContentType.JSON)
                            .addQueryParam("key", "qaclick123")
                            .addFilter(RequestLoggingFilter.logRequestTo(printStream))
                            .addFilter(ResponseLoggingFilter.logResponseTo(printStream))
                            .build();
        }
        return requestSpecification;
    }

    public ResponseSpecification responseSpecification()
    {
        responseSpecification=new ResponseSpecBuilder()
                .expectStatusCode(200)
                .expectContentType(ContentType.JSON)
                .build();
        return responseSpecification;
    }

    public static String getPropValue(String key)
    {
        Properties prop=new Properties();
        try {
            FileInputStream fileInputStream = new FileInputStream
                    ("./src/test/java/resources/config/config.properties");
            prop.load(fileInputStream);
        }
        catch (FileNotFoundException fileNotFoundException)
        {
            fileNotFoundException.printStackTrace();
            throw new RuntimeException("failed to find the config properties file....");
        }
        catch (IOException ioException)
        {
            ioException.printStackTrace();
            throw new RuntimeException("failed to read properties in the file....");
        }
        return prop.getProperty(key);
    }

    public String getJsonPath(Response response,String key)
    {
        String resp=response.asString();
        JsonPath jsonPath=new JsonPath(resp);
        return jsonPath.get(key).toString();
    }
}
