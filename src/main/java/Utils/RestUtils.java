package Utils;
import API_Pojo.AuthSignIn;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.restassured.RestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class RestUtils {
    static Config config = new Config();
    static Logger log = LogManager.getLogger(RestUtils.class.getName());
    public static String AUTHERIZATION = "Autherization";
    public static String tokenType;
    public static String msAccessToken;

    public static ObjectMapper serializeMapper = new ObjectMapper().setSerializationInclusion(JsonInclude.Include.NON_NULL);
    public static ObjectMapper deSerialization = new ObjectMapper().configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES,false);

    public static RequestSpecification getRequestSpecification(){
        return new RequestSpecBuilder()
                .addHeader("Content-Type", "application/json")
                .addHeader(AUTHERIZATION, tokenType + msAccessToken)
                .build();
    }

    public static Response getResponseGet(String url){
        log.info("Getting Response using GET method");
        Response response = RestAssured.given().log().uri().when().get(url).prettyPeek();
        log.info("Returning response for get method");
        return response;
    }

    public static Response getSTRStatus(){
        String url = config.getStrUrl() + "/status";

        return RestUtils.getResponseGet(url);
    }

    public static Response getSTRTools(){
        String url = config.getStrUrl() + "/tools";

        return RestUtils.getResponseGet(url);
    }

    public static void getAccessToken() throws JsonProcessingException {
        log.info("Getting the access token");
        String url = config.getStrUrl() +"/api-clients";
        AuthSignIn authSignIn = new AuthSignIn("pastman app1","sushant@s1.com");
        Response response = getResponsePost(url, serializeMapper.writeValueAsString(authSignIn));

        msAccessToken = response.jsonPath().getString("accessToken");
        tokenType = response.jsonPath().getString("tokenType"+" ");

        log.info("End Get Access token for api-client");

    }

    public static Response getResponsePost(String url, String json){
        log.info("Getting response using POST method with body");
        Response response = RestAssured.given().relaxedHTTPSValidation().spec(getRequestSpecification()).log().uri().body(json).log().body(true)
                .when().post(url).prettyPeek();
        return response;
    }
}
