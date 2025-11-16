package shapBasedProject;

public class Triangle implements TwoDShape{

	double side1,side2,side3;
	Triangle(double side1 , double side2, double side3){
		this.side1=side1;
		this.side2=side2;
		this.side3=side3;
		
	}
	@Override
	public void area() {
		double area = side1*side2*(1.0/2);
		System.out.println("Area of Triangle is "+area+" Sq.Unit");
	}
	
	@Override
	public void perimeter() {
		double perimeter = side1+side2+side3;
		System.out.println("Perimeter of Triangle is : "+perimeter+" Sq.unit");
	}
}

