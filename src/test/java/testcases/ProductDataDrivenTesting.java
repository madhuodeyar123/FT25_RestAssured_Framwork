package testcases;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.notNullValue;

import java.util.Map;

import org.testng.annotations.Test;

import POJO.Product;
import Payload.PayLoad;
import io.restassured.http.ContentType;
import routes.Routes;

public class ProductDataDrivenTesting extends BaseClass
{
	
    @Test(dataProvider = "jsonDataProvider",dataProviderClass=Utiles.DataProviders.class)
	public void addNewProduct(Map<String,String>data)
	{
		String title=data.get("title");
	    Double price=Double.parseDouble(data.get("price"));
	    String description=data.get("description");
	    String image=data.get("image");
	    String category=data.get("category");

		
       Product product= new Product(title,price,description,image,category);
		
	int productid=	given()
		 .body(product)
		 .contentType(ContentType.JSON)
		 
		 .when()
		  .post(Routes.Product_create)
		  
		  .then()
		   .statusCode(201)
		   .body("id", notNullValue())
		   .body("title", equalTo(product.getTitle()))
		   .extract().jsonPath().getInt("id");
		  // .log().all();
	System.out.println("Product Id :=========>>>>>>>"+productid);
	}
}
