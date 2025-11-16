package ECommerceProject;

import java.util.*;


public class CartOperation implements AddToCart {
	
	List<Product> cart = new ArrayList<>();

	@Override
	public void addProduct(Product p) {
		cart.add(p);
		System.out.println(p+ " added to your cart .");
		
	}

	@Override
	public void removeProduct(int productId) {
		
		
	}

	@Override
	public void viewCart() {
		// TODO Auto-generated method stub
		
	}

	@Override
	public double totalAmount() {
		// TODO Auto-generated method stub
		return 0;
	}

}
