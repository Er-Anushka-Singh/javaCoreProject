package ECommerceProject;

public interface AddToCart  {

	void addProduct(Product p);
	void removeProduct(int productId);
	void viewCart();
	double totalAmount();

}
