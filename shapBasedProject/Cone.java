package shapBasedProject;

public class Cone implements ThreeDShape{
	
	double r, l;
	Cone(double r, double l){
		this.r=r;
		this.l=l;
	}
	
	@Override
	public void volume() {
		double vol=Math.PI*r*r*l/3;
		System.out.println("Volume of Cone is : "+vol +" Sq.Unit");
	}
	
	@Override
	public void lsa() {
		double las= Math.PI*r*l;
		System.out.println("LAS of cone : "+las+" Sq.Unit");
	}
	
	@Override
	public void tsa() {
		double tsa= Math.PI*r*(r+l);
		System.out.println("TAS of cone : "+tsa+" Sq.Unit");
	}

}