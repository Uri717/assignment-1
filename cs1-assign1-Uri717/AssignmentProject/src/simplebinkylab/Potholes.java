package simplebinkylab;

import java.awt.Color;

import binky.Robot;

public class Potholes {

    // Your code (including a main method) goes here
	Robot Binky = new Robot();{
		
		for(int i = 0; i < 7; i++){
				
	}
		Binky.turnRight();
		Binky.moveForward();
	
	   if (Binky.getSquareColor().equals(Color.BLACK)); {  
		      
		      Binky.turnLeft();
		      Binky.turnLeft();
		      Binky.moveForward();
		      Binky.turnRight();
		      
		      Binky.moveForward();
	   }
	
		  if (Binky.getSquareColor().equals(Color.WHITE)) { 
			  while(Binky.getSquareColor().equals(Color.WHITE)) {
				  Binky.paintSquare(Color.GRAY);
			  }
		  
			}
		  
		} //robot end
	}//main end

