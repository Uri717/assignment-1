package simplebinkylab;

import binky.Robot;

public class Breadcrumb{

    public static void main(String[] args) {
        // Your code goes here
    	Robot Binky = new Robot();
    	
    	while (Binky.isClear()) {  
    		  Binky.moveForward();  
    		}
    		  
    	 if (Binky.squareHasBreadcrumb()) {  
    		 Binky.pickUpBreadcrumb();
    		 Binky.turnRight();  
    	
    	}
    		  
    }//main end
}//class end
