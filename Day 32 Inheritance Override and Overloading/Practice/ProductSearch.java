public class ProductSearch {
	
	public void search(String productName)
	{
		System.out.println("Searching catalog for : " + productName);
	}
	
	public void search (String productName, double maxPrice)
	{
		System.out.println("Searching for : " + productName + " Under Rs. " + maxPrice);
		
	}
	
	public void search (int productId)
	{
		System.out.println("Fetching exact product ID #" + productId );
	}
	
	public static void main(String[] args) {
		ProductSearch store = new ProductSearch();
		
		store.search("Smartphone");
		store.search("Smartphone", 25000);
		store.search(1078);
	}
}
