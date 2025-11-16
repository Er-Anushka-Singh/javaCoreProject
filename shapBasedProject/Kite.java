package shapBasedProject;

public class Kite implements TwoDShape{
	
	double d1 ,d2, a,b;  //diagonal
	Kite(double d1 , double d2, double a, double b){
		this.d1=d1;
		this.d2=d2;
		this.a=a;
		this.b=b;
	}
	
	@Override
	public void area() {
		double area = d1*d2*(1.0/2);
		System.out.println("Area of Kite is : "+area+" Sq.Unit");
	}
	
	@Override
	public void perimeter() {
		double perimeter= 2*(a+b);
		System.out.println("Perimeter of Kite is : "+perimeter+" Sq.Unit");
	}

}

