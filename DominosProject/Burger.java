package DominosProject;


public class Burger implements Eatable {
	
        String name;
		String size;
		String categories;
		
		Burger(String name, String size, String categories){
			this.name=name;
			this.size=size;
			this.categories=categories;
		}
		
		@Override
		public void eat() {
			System.out.println("Yummy ! you have choosen Great Burger !  Enjoy it ");
		}
		
		@Override
		public void size() {
			System.out.println("Size has been selected "+size);
		}
		@Override
		public void categories() {
		System.out.println("Categories has been selected "+categories);
		}

		@Override
		public void price() {
			if(size.equalsIgnoreCase("Small"))
			System.out.println("Your price is : Rs100");
			if(size.equalsIgnoreCase("Medium"))
					System.out.println("Your price is : Rs200");
			if(size.equalsIgnoreCase("Large"))
				System.out.println("Your price is : Rs300");
			
		}

		@Override
		public void name() {
			System.out.println("You have selected pizza is : "+name);
			
		}
		}




