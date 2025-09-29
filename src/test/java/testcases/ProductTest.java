package testcases;
import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.notNullValue;
import static org.hamcrest.Matchers.equalTo;

import java.util.List;

import org.apache.poi.xwpf.usermodel.BodyElementType;
import org.testng.Assert;
import org.testng.annotations.Test;

import POJO.Product;
import Payload.PayLoad;
import Utiles.ConfigReader;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import routes.Routes;

public class ProductTest extends BaseClass
{
ConfigReader Configreader;

@Test
  public void getAllProducts()
  {
	  given()
	  
	  .when()
	    .get(Routes.Get_all_products)
	  
	  .then()
	    .statusCode(200)
	    .log().all();
	  }
	
    @Test
	public void getProductById() throws Exception
	{
		ConfigReader configReader=new ConfigReader();
		
		int productId=configReader.getIntProperty("productId");
		
		given()
		 .pathParam("id", productId)
		
		.when()
		 .get(Routes.Get_product_by_id)
		 
		.then()
		.statusCode(200)
		.log().body();
		}
	
    @Test
	public void getproductByLimit()
	{
		given()
		.pathParam("limit", 4)
		
		.when()
		 .get(Routes.Get_products_by_limit)
		 
		 .then()
		   .statusCode(200);
		   
	}
	@Test
	public void getAllCategories()
	{
		given()
		
		.when()
		  .get(Routes.Get_All_Categories)
		  
		 .then()
		 .statusCode(200)
		 .log().all();
	}
	@Test
	public void getProductWithSpecificCategory()
	{
		given()
		.pathParam("category","electronics" )
		
		.when()
		 .get(Routes.Get_Prouduct_With_Specific_category)
		 
		 .then()
		 .statusCode(200)
		 //.body("category",everyItem(equalTo("electronics")))
		 .log().all();
	}
	
	//Get products in descending orders
	@Test
	public void getsortedProductsDesc()
	{
	  Response response	=given()
			.pathParam("order", "desc")  
		
		.when()
		  .get(Routes.Get_product_By_Sort);
		
	      List<Integer>	productIds=response.jsonPath().getList("id",Integer.class);
		
		isSortedDescending(productIds);
		
		Assert.assertEquals(isSortedDescending(productIds), false);
		
		
}
	
	@Test
	public void getsortedProductsAsc()
	{
	  Response response	=given()
			.pathParam("order", "asc")  
		
		.when()
		  .get(Routes.Get_product_By_Sort);
		
	      List<Integer>	productIds=response.jsonPath().getList("id",Integer.class);
		
		isSortedAscending(productIds);
		
		Assert.assertEquals(isSortedAscending(productIds), false);
		
		
}
	@Test
	public void createNewProduct()
	{
		Product product= PayLoad.productPayload();
		
		given()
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
		
	}
//@Test
	public void updateproduct() throws Exception
	{
		Product updateProduct = PayLoad.productPayload();//to update some random data
		 Configreader = new ConfigReader();
		int productid= Configreader.getIntProperty("productId");
		
		given()
		 .body(updateProduct)
		 .contentType(ContentType.JSON)
		 .pathParam("id", productid)
		 
		.when()
		 .post(Routes.Product_update)
		 
		 .then()
		 .statusCode(200)
		
		.body("title", equalTo(updateProduct.getTitle()))
		 .log().all();
	}
	@Test
	public void deleteProduct() throws Exception
	{
		Configreader =new ConfigReader();
		int productid = Configreader.getIntProperty("productId");
		
		given()
		.pathParam("id", productid)
		
		.when()
		 .delete(Routes.Product_Delate)
		
		.then()
		.statusCode(200)
		.log().all();
	}
	
	
	
	
	
	
}
