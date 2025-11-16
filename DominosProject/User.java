package DominosProject;

import java.util.Scanner;

public class User {
	public static void main(String[] args) {
		
	
	Scanner sc = new Scanner(System.in);
	Dominos d = new Dominos();
	char c;
	do {
		d.selectFastFood();
		System.out.println("Press Y/y to be continue");
		c = sc.next().charAt(0);
	}while(c=='Y'||c=='y');
	System.out.println("============Order has been Conform ===========");
	
	
	}

}
