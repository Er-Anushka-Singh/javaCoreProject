package DominosProject;

public class Juice implements Drinkable {
	
    String name;
	String size;
	String addOn;
	
	Juice(String name,String size ,  String addOn){
		this.addOn=addOn;
		this.name=name;
		this.size=size;
	}

	@Override
	public void drink() {
		System.out.println("Awesome ! You have Choosen Orange Juice ! Enjoy it ");
		
	}

	@Override
	public void price() {
		if(size.equalsIgnoreCase("Small"))
			System.out.println("You have to pay Rs40");
		if(size.equalsIgnoreCase("Medium"))
			System.out.println("You have to pay Rs80");
		if(size.equalsIgnoreCase("Large"))
			System.out.println("You have to pay Rs120");
		
	}

	@Override
	public void size() {
		System.out.println("Your have selected size : "+size);
		
	}

	@Override
	public void addOns() {
		System.out.println("If you want addOn  "+addOn);
		
	}

	@Override
	public void name() {
	   System.out.println("You have selected "+name);
		
	}
	
}
