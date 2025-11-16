package shapBasedProject;

public class Cylinder implements ThreeDShape {
	
	double r,h;
	Cylinder(double r, double h){
		this.h=h;
		this.r=r;
	}
	@Override
	public void volume() {
		double vol=Math.PI*r*r*h;
		System.out.println("Volume of Cylinder is : "+vol+" Cu. Unit");
	}
	@Override
	public void lsa() {
		double lsa=2*Math.PI*r*h;
		System.out.println("LSA of cylinder is : "+lsa+" Sq. Unit");
	}
	
	@Override
	public void tsa() {
		double tsa= 2*Math.PI*r*(r+h);
		System.out.println("TSA of cylinder is : "+tsa+" Sq.Unit");
	}

}
