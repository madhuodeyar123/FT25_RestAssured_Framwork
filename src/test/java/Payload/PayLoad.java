package Payload;

import java.util.Random;

import com.github.javafaker.Faker;

import POJO.Product;


public class PayLoad {
	
		//payload for product
		
		private static String categories[]= {"electronics","furnitures","clothing","books","beauty"};
		
		public static Product productPayload()
		{
			Faker faker =new Faker();
			 
			Random random =new Random();
		
			String title=faker.commerce().productName();
			
			double price = Double.parseDouble(faker.commerce().price());
			
			String description= faker.lorem().sentence();
			
			String category= categories[random.nextInt(categories.length)];
			
			String imageUrl="https://i.pravatar.cc";
			
			Product product= new Product(title,price,description,category,imageUrl);
     
			return product;
	
		}
	

}
