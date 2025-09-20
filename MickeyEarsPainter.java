import org.code.neighborhood.*;
public class MickeyEarsPainter extends PainterPlus {

   /* ------------------ Subclass Explanation ------------------
   *  The paintEars subclass creates the top part 
   *  of my Mickey Mouse Project which are the ears.
   * ---------------------------------------------------------
   */
  public void paintEars(){
    //Takes the painter where it needs to start
    setPaint(3);
    move();
    move();
    turnRight();
    move();
    
    //Starts creating the black outline of the Mickey Ear by the move, paint, and turn methods
    move();
    paint("black");
    move();
    paint("black");
    move();
    paint("black");
    turnLeft();
    
    setPaint(7);
    while (hasPaint()) {
      move();
      paint("black");
    }

    setPaint(10);
    turnLeft();
    move();
    paint("black");
    move();
    paint("black");

    turnLeft();
    setPaint(2);
    while(hasPaint()){
      move();
      paint("black");
    }

    setPaint(3);
    while(hasPaint()){
    turnLeft();
    move();
    paint("black");
    }

    setPaint(3);
    turnLeft();
    move();
    move();
    move();

    setPaint(4);
    move();
    paint("black");
    move();
    paint("black");

    turnLeft();
    move();
    paint("black");
    turnLeft();
    move();
    paint("black");

    setPaint(2);
    move();
    paint("black");
    move();
    paint("black");

    //Moves the painter away from the Mickey mouse drawing to the left corner
    while(canMove()){
       if(facingWest()){
        move();
        turnLeft();
        move();
       }
      else{
        turnLeft();
      }
     }
    }
  }