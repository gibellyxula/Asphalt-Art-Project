import org.code.neighborhood.*;
public class MickeyPantsPainter extends PainterPlus{
  /* ------------------ Subclass Explanation ------------------
   * The paintPants subclass was created to create Mickey Mouse's 
   red pants. This code paints three lines on the grid.
   * ---------------------------------------------------------
   */
  public void paintPants(){
   //Moves the painter to where the pants should start being painted
    move();
    move();
    turnRight();
    move();
    move();
    move();
    move();
    move();
    move();
    move();
    setPaint(1);
    paint("red");

    //The pants are being painted red with the move, turns, and paint methods
    turnLeft();
    setPaint(7);
    while(hasPaint()){
      move();
      paint("red");
    }
   
    turnRight();
    move();
    setPaint(1);
    paint("red");
    
    turnRight();
    setPaint(7);
    while(hasPaint()){
      move();
      paint("red");
  }

    turnLeft();
    move();
    turnLeft();
    move();
    setPaint(1);
    paint("red");
    
    setPaint(5);
    while(hasPaint()){
      move();
      paint("red");
  }

    //The painter moves to the corner of the drawing
    while(canMove()){
       if(!facingEast()){
        move();
        turnRight();
       }
       else{
        turnRight();
      }
     }
    
    }
 }