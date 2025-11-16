
package shapBasedProject;

public interface Shape {

	 
	// it is temprory , and use only  in interface or feature avaiable on interface
		default public  void rotate() {
			System.out.println("Shape rotate");
		}
	}
