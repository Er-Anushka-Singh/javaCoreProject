package VenderMachineProject;


import java.util.Scanner;

public class VenderMachine {
               
	{
		System.out.println("--------Welcome to VENDER MACHINE! ------------");
	}
	
	     Scanner sc = new Scanner(System.in);
	     
	     public void Drink() {
	    	 Beverage b1 = selectDrink();
	    	 b1.drink();
	    	 b1.description();
	    	 b1.name();
	         b1.getPrice();
	         
	     }
	
	public Beverage selectDrink() {
		System.out.println("Press 1 for coffee  ");
		System.out.println("Press 2 for Juice   ");
		System.out.println("Press 3 for Wine     ");
		int choice = sc.nextInt();
		if(choice==1) {
			System.out.println("Your are selected coffee   ");
			System.out.println("Enter the coffee name ");
			sc.nextLine();
			String name=sc.nextLine();
			
			System.out.println("Enter the Description ! Ex - Milk & Suger ");
			String addDescription = sc.nextLine();
			
			return new Coffee(name,addDescription);
		}
		else if(choice==2) {
			System.out.println("Your are selected Juice  ");
			System.out.println("Enter the juice name ");
			sc.nextLine();
			String name=sc.nextLine();
			System.out.println("Enter the Description ! Ex - ice or normal ");
			String addDescription = sc.nextLine();
			
			return new Juice(name,addDescription);	
		}
		else if (choice==3) {
			System.out.println("Your selected Wine  ");
			System.out.println("Enter the Wine name ");
			sc.nextLine();
			String name=sc.nextLine();
			
			System.out.println("Enter the Description !  ");
			String addDescription = sc.nextLine();
			
			return new Wine(name,addDescription);
			
		}
		else {
			System.out.println("Invalid Choice ! ------");
			return selectDrink();
		}
	}
	     
}
