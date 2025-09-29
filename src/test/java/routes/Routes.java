package routes;

public class Routes {
	public static final String	Base_URL="https://fakestoreapi.com/";
	
	//product modul
	//Cart modul
	//User Modul
	//auth Modul
	
    public static final String Get_all_products="/products";
	public static final String Get_product_by_id="/products/{id}";
	public static final String Get_products_by_limit="/products?limit={limit}";
	public static final String Get_product_By_Sort="/products?sort={order} ";
	public static final String Get_All_Categories= "/products/categories ";
	public static final String Get_Prouduct_With_Specific_category="/products/category/{category}";
	public static final String Get_categoies_By_Asc_desc="/products/category/jewelery?sort=desc";
	public static final String Product_create="/products";
	public static final String Product_update="/products/{id}";
	public static final String Product_Delate="/products/{id}";
}

