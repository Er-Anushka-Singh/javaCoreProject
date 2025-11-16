package VenderMachineProject;

public class Coffee implements Beverage {
    
	String name, addDescription;
	Coffee(String name,String addDescription){
	   this.name=name;
		this.addDescription=addDescription;
		
	}
	@Override
	public void name() {
		
		System.out.println("Mr/Mr's/Miss ! "+name+ "...... Thankyou ! Enjoy your drink ! ");
	}
	@Override
	public void description() {
	   	
	   	System.out.println("Your Description ! can Got It : "+addDescription);
	}
	
	@Override
	public void drink() {
		System.out.println(name+"..... Let's Drink It ! ");
		
	}
	@Override
	public void getPrice() {
		double price = 500.0;
		System.out.println(name +" You have Pay only and only Rs "+price+" Thankyou for coming "
				+ ". Next Welcome will soon");
	}
	
}