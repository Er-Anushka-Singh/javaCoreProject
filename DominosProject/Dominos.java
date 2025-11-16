package DominosProject;


import java.util.Scanner;

public class Dominos {
	
	{
		System.out.println("-------Hurry up ! if You r Hungry---------");
	}
	
	Scanner sc= new Scanner(System.in);
	
	public  void  selectFastFood() {
		
		System.out.println("Press 1 for Eatable ");
		System.out.println("Press 2 for Drinkable ");
		int choice = sc.nextInt();
		if(choice==1) {
			System.out.println("You have selected Eatable !");
		     Eatable e = selectEatable();
		     e.name();
		     e.size();
		     e.categories();
		     e.eat();
			 e.price();
		}
		else if (choice==2) {
			System.out.println("You have selected Drinkable !");
			Drinkable d = selectDrinkable();
			d.name();
			d.size();
			d.addOns();
			d.drink();
			d.price();
			
		}
		else {
			System.out.println("Your choice has been Invalid ! Select Valid choice ");
			selectFastFood();
		}
	}
	
	public Eatable selectEatable() {
		System.out.println("Press 1 for Pizza ");
		System.out.println("Press 2 for Burger ");
		System.out.println("Press 3 for Desert");
	    int choice= sc.nextInt();
	    if(choice==1) {
	    	System.out.println("You are selected Pizza ");
	    	System.out.println("Enter the name of Pizza ");
	    	sc.nextLine();
	    	String name = sc.nextLine();
	    	System.out.println("Enter the size of Pizza ");
	    	String size = sc.nextLine();
	    	System.out.println("Enter the categories");
	    	String categories= sc.nextLine();
	    	return new Pizza(name,size,categories);	
	    }
	    else if(choice==2) {
	    	System.out.println("You are selected Burger ");
	    	System.out.println("Enter the name of Burger ");
	    	sc.nextLine();
	    	String name = sc.nextLine();
	    	System.out.println("Enter the size of Burger ");
	    	String size = sc.nextLine();
	    	System.out.println("Enter the categories");
	    	String categories= sc.nextLine();
	    	return new Burger(name,size,categories);	
	    }
	    else if(choice==3) {
	    	System.out.println("You are selected Desert ");
	    	System.out.println("Enter the name of Desret ");
	    	sc.nextLine();
	    	String name = sc.nextLine();
	    	System.out.println("Enter the size of Desert ");
	    	String size = sc.nextLine();
	    	System.out.println("Enter the categories");
	    	String categories= sc.nextLine();
	    	return new Desert(name,size,categories);	
	    }
	    else {
	    	System.out.println("Your choice has been Invalid ! Pls select Correct Choice ");
	    	return selectEatable();
	    }
	    }
	
	    public Drinkable selectDrinkable() {
			System.out.println("Press 1 for ColdDrink ");
			System.out.println("Press 2 for  juice ");
			System.out.println("Press 3 for Wine");
		    int choice= sc.nextInt();
		    if(choice==1) {
		    	System.out.println("You are selected ColdDrink ");
		    	System.out.println("Enter the name of ColdDrink ");
		    	sc.nextLine();
		    	String name = sc.nextLine();
		    	System.out.println("Enter the size of ColdDrink ");
		    	String size = sc.nextLine();
		    	System.out.println("Enter the addOn ex- ice etc");
		    	String addOn= sc.nextLine();
		        return new ColdDrink(name,size,addOn);
		    }
		    else if(choice==2) {
		    	System.out.println("You are selected juice ");
		    	System.out.println("Enter the name of juice ");
		    	sc.nextLine();
		    	String name = sc.nextLine();
		    	System.out.println("Enter the size of juice ");
		    	String size = sc.nextLine();
		    	System.out.println("Enter the addOn ex- ice etc ");
		    	String addOn= sc.nextLine();
		    	return new Juice(name,size,addOn);
		    	
		    }
		    else if(choice==3) {
		    	System.out.println("You are selected wine ");
		    	System.out.println("Enter the name of wine ");
		    	sc.nextLine();
		    	String name = sc.nextLine();
		    	System.out.println("Enter the size of wine ");
		    	String size = sc.nextLine();
		    	System.out.println("Enter the addOn ex-ice etc ");
		    	String addOn= sc.nextLine();
		    	return new Wine(name,size,addOn);
		    	
		    }
		    else {
		    	System.out.println("Your choice has been Invalid ! Pls select Correct Choice ");
		    	return selectDrinkable();
		    }
	
	
	
	
	}

}

