package POJO;

public class Product {
	
	String title;
    Double price;
    String description;
    String image;
    String category;

    public Product(String title,Double price,String description,String image,String category) 
    {
    	this.title=title;
    	this.price=price;
    	this.description=description;
    	this.image=image;
    	this.category=category;
    }
	
	public String getTitle() {
		return title;
	}
	public void setTitle(String title) {
		this.title = title;
	}
	public Double getPrice() {
		return price;
	}
	public void setPrice(Double price) {
		this.price = price;
	}
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}
	public String getImage() {
		return image;
	}
	public void setImage(String image) {
		this.image = image;
	}
	public String getCategory() {
		return category;
	}
	public void setCategory(String category) {
		this.category = category;
	}
	
}
