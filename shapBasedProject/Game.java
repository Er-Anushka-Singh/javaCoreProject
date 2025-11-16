package shapBasedProject;

import java.util.Scanner;

public class Game {
	{
		System.out.println("Game has Started !..........");
	}
		   Scanner sc = new Scanner(System.in);
		   
		   
		   public void selectShape() {
			   System.out.println("Press 1 for ===> TwoDShape ");
			   System.out.println("Press 2 for ===> ThreeDShape ");
			   int choice= sc.nextInt();
			   if(choice==1) {
				   System.out.println("You have selected 2D Shape ");
				   TwoDShape t1 = selectTwoDShape();
                     t1.area();
                     t1.perimeter();
			   
			   }
			   else if(choice == 2) {
				   System.out.println("You have selected 3D Shape ");
			    ThreeDShape t1 = selectThreeDShape();
			    t1.volume();
			    t1.lsa();
			    t1.tsa();
			    
			   }
			   else {
				   System.out.println("You have Entered Invaild Choice ");
				    selectShape();
			   }
		   }
		   
		   public TwoDShape  selectTwoDShape() {
			   System.out.println("press 1 for circle");
			   System.out.println("press 2 for Rectrangle ");
			   System.out.println("Press 3 for Triangle ");
			   System.out.println("Press 4 for Oval ");
			   System.out.println("Press 5 for Square ");
			   System.out.println("Press 6 for Kite ");
			   int choice =sc.nextInt();
			 if(choice == 1) {
				 System.out.println("You have selected Circle ");
				 System.out.println("Enter the Radius: ");
				 double r = sc.nextDouble();
			     return new Circle(r);	 
			 }else if(choice== 2) {
				 System.out.println("You have selected Rectarngle");
				 System.out.println("Enter the Length : ");
				 int l = sc.nextInt();
			   System.out.println("Enter the Width");
			   int w = sc.nextInt();
			 return new Rectangle(l,w);  
			 }
			 else if(choice ==3) {
				 System.out.println("You are selected Triangle");
				 System.out.println("Enter the side1 ");
				 double s1 = sc.nextDouble();
			     System.out.println("Enter the side2 ");
			     double s2 = sc.nextDouble();
			     System.out.println("Enter the side3 ");
			     double s3 = sc.nextDouble();
			     
			     return new Triangle(s1,s2,s3);
			 }
			 else if (choice ==4) {
				 System.out.println("You are selected Oval ");
				 System.out.println("Enter the semi-major axise ");
				 double a = sc.nextDouble();
				 System.out.println("Enter the semi-minor axise ");
				 double b = sc.nextDouble();
				 return new Oval(a,b);
			 }
			 else if(choice ==5) {
				 System.out.println("You are selected Square ");
				 System.out.println("Enter the side  ");
				 double side= sc.nextDouble();
				 return new Square(side);
				 
			 }
			 else if (choice==6) {
				 System.out.println("You are selected Kite ");
				 System.out.println("Enter the digonal 1 ");
				 double d1= sc.nextDouble();
			     System.out.println("Enter the diagonal 2 ");
			     double d2 = sc.nextDouble();
			     System.out.println("Enter the side a ");
			      double a = sc.nextDouble();
			      System.out.println("Enter the side b ");
			      double b = sc.nextDouble();
			      
			      return new Kite(d1,d2,a,b);
			 }
			 else {
				 System.out.println("You have enter invalid Choice ");
				 return selectTwoDShape();
			 }
		   }
		   
		   public ThreeDShape selectThreeDShape() {
			   System.out.println("press 1 for cylinder");
			   System.out.println("press 2 for Cone ");
			   System.out.println("Press 3 for Cube ");
			   int choice =sc.nextInt();
			 if(choice == 1) {
				 System.out.println("You have selected Cylinder ");
				 System.out.println("Enter the Radius: ");
				 double r = sc.nextDouble();
				 System.out.println("Enter the height : ");
				 double h = sc.nextDouble();
				 return new Cylinder(r,h);	 
			 }else if(choice== 2) {
				 System.out.println("You have selected  Cone");
				 System.out.println("Enter the Radius : ");
				 double r = sc.nextDouble();
			   System.out.println("Enter the Length : ");
			   double l = sc.nextDouble();
			    return new Cone(r,l);
			 }
			 else if(choice==3) {
				 System.out.println("You have selected cube");
				 System.out.println("Enter the side a :");
				 double a = sc.nextDouble();
				 return new Cube(a);
			 }
			 else {
				 System.out.println("You have enter invalid Choice ");
				 return selectThreeDShape();
			 }
		   
		   
   
		   }
	   
		   

}
