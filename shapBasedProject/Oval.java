package shapBasedProject;


public class Oval implements TwoDShape{

	/*
	 * a= semi-major axes
	 * b= semi-minor axes
	 * 
	 */
	
	
	double a,b;
	
	Oval(double a , double b ){
		this.a=a;
		this.b=b;
	}
	
	
	@Override
	public void area() {
		double area = Math.PI*a*b;
		System.out.println("Area of Oval is :  "+area+" Sq.unit");
	}
	
	@Override
	public void perimeter() {
		double perimeter = Math.PI*(3*(a+b)-(Math.sqrt((3*a+b))*(a+3*b)));
		System.out.println("Perimeter of Oval is : "+perimeter+" Sq.Unit");
	}
	
}

