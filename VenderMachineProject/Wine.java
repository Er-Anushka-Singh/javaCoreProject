package VenderMachineProject;

public class Wine implements Beverage{

	String name, addDescription;
	Wine(String name,String addDescription){
		this.addDescription=addDescription;
		
		this.name=name;
	}
	@Override
	public void name() {
		
		System.out.println("Mr/Mr's/Miss ! "+name+ " .......Thankyou ! Enjoy your drink ! ");
	}
	public void description() {
	   	
	   	System.out.println("Your Description ! can Got It : "+addDescription);
	}
	
	public void drink() {
		System.out.println(name+"....... Let's Drink It ! ");
		
	}
	public void getPrice() {
		double price = 4000.0;
		System.out.println(name +" You have Pay only and only Rs "+price+" Thankyou for coming "
				+ ". Next Welcome will soon");
	}
}
