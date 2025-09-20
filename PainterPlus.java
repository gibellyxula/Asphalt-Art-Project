import org.code.neighborhood.*;
public class PainterPlus extends Painter {

  //The painter turns right
  public void turnRight(){
    turnLeft();
    turnLeft();
    turnLeft();
  }

  //The painter takes all the paint from the paint bucket
  public void takeAllPaint(){
  while(isOnBucket()){
    takePaint();
  }

     }
//The painter continues to move if there aren't any obstacles
  public void moveFast(){
    while(canMove()){
      move();
    }
     
  }
//The painter will paint and move until there is no paint in the paint bucket
  public void paintToEmpty(String color){
    while(hasPaint()){
      move();
      paint("white");
     
    }
  }
//The painter will move and turn to create a donut shape
public void paintDonut(String color){
while(hasPaint()){
  move();
  paint("white");
  turnRight();
  move();
  paint("white");
}

 

}
//The painter turns 180 degrees
public void turnAround(){
  turnLeft();
  turnLeft();
}

 
}
