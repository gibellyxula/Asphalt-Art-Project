import org.code.neighborhood.*;
public class MickeyBasePainter extends PainterPlus {
     /* ------------------ Subclass Explanation ------------------
   *  The paintBase subclass creates the second part of Mickey
      Mouse's body. This paints two more lines of Mickey Mouse's
      body.
   * ---------------------------------------------------------
   */
  public void paintBase(){
    //Takes the painter to the correct starting position
    move();
    move();
    turnRight();
    move();
    move();
    move();
    move();
    move();

    //Starts painting the rest of the body of Mickey Mouse black by moving, turning, and painting
    turnLeft();
    setPaint(6);
    while(hasPaint()){
      move();
      paint("black");
    }
    //
    setPaint(1);
    move();
    turnRight();
    move();
    paint("black");
    turnRight();

    setPaint(7);
    while(hasPaint()){
      move();
      paint("black");
    }
    
    move();
    
    //Moves the painter to the corner of the Mickey Mouse drawing
    while(canMove()){
       if(!facingNorth()){
        move();
        turnRight();
       }
       else{
        turnRight();
      }
     }
    
    }
    
  }