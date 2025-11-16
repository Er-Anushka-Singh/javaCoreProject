package shapBasedProject;

public class Cube implements ThreeDShape{
	
	double a;
	Cube(double a){
		this.a=a;
	}
	
	@Override
	public void volume() {
		double vol= a*a*a;
		System.out.println("Volume of cube is : "+vol+" Sq. Unit");
	}
	@Override
	public void lsa() {
		double lsa= 4*a*a;
		System.out.println("LSA of cube is : "+lsa+" Sq. Unit");
	}
	
	@Override
	public void tsa() {
		double tsa= 6*a*a;
		System.out.println("TSA of cube is "+tsa+" Sq.Unit");
	}

}