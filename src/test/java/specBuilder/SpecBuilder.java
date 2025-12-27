package specBuilder;

import org.hamcrest.Matchers;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.specification.ResponseSpecification;
import io.restassured.specification.RequestSpecification;


public class SpecBuilder {
	
	public RequestSpecification request(String body, String content)
	{
		RequestSpecBuilder rs = new RequestSpecBuilder();
		RequestSpecification req = rs.setBody(body).setContentType(content).setRelaxedHTTPSValidation().build();
		return req;	
	}
public ResponseSpecification response(int code, String line, long time)
{
	ResponseSpecBuilder rs = new ResponseSpecBuilder();
	ResponseSpecification res = rs.expectStatusCode(code).expectStatusLine(line).expectResponseTime(Matchers.lessThanOrEqualTo(time)).build();
	return res;		
}
}
