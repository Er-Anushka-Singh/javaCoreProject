package ECommerceProject;

public class BuyProduct implements Buy {

	@Override
	public void buyProduct(Product p) {
		System.out.println("You bought the product : ");
		p.showDetails();
		System.out.println("Payment done of amount : "+p.getPrice());
		
	}

	@Override
	public void orderSummary() {
		System.out.println("Your order will be delivered within 3-4 business days ");
		
	}

	

}
