package VenderMachineProject;

import java.util.Scanner;

public class User {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		VenderMachine v1 = new VenderMachine();
		char c;
		do {
			v1.Drink();
			System.out.println("To be Continue press Y/y ...");
			c= sc.next().charAt(0);
			
		}while(c=='Y'||c=='y');
		 System.out.println("==========Thankyou ! See you Soon ============");

	}

}
