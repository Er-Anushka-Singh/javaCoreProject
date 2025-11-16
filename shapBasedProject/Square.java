package shapBasedProject;

public class Square implements TwoDShape{
	
	double side;
	Square(double side){
		this.side=side;
	}
	@Override
	public void area() {
		double area= side*side;
		System.out.println("Area of square is : "+area+" Sq.Unit ");
		
	}
	@Override
	public void perimeter() {
		double perimeter= 4*side;
		System.out.println("Perimeter of square is : "+perimeter+ " Sq.Unit");
		
	}

}
