package AutoRestApis;

import Utils.RestUtils;
import com.fasterxml.jackson.core.JsonProcessingException;
import io.restassured.response.Response;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.Assert;
import org.testng.annotations.Test;

public class SimpleToolRentalApi {

    private static final Logger log = LoggerFactory.getLogger(SimpleToolRentalApi.class);

    @Test
    public void getSTRStatus(){
        log.info("Getting status up/down");
        Response response = RestUtils.getSTRStatus();
        Assert.assertEquals(response.getStatusCode(), 200);
    }

    @Test
    public void getSTRTools(){
        log.info("Getting tools data");
        Response response = RestUtils.getSTRTools();
        Assert.assertEquals(response.getStatusCode(), 200);

    }
    @Test
    public void gwtToken() throws JsonProcessingException {
        log.info("Before class - Get api-client access token");
        RestUtils.getAccessToken();
    }
}
