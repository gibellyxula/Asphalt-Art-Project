import org.code.neighborhood.*;
public class MickeyButtonPainter extends PainterPlus {
  /* ------------------ Subclass Explanation ------------------
   * The MickeyButtonPainter subclass was created to create 
   the buttons on Mickey Mouse's pants. This only paints two
   squares.
   * ---------------------------------------------------------
   */
  public void paintButton(){
    //Moves the painter to the starting position
    move();
    move();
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
    move();
    
    //Paints one of the buttons yellow
    setPaint(1);
    paint("yellow");

    //Moves the painter to make the other button
    turnLeft();
    move();
    move();
    move();
    
    //Paints the other button yellow
    setPaint(1);
    paint("yellow");

    //Moves the painter to corner with the other painters
    while(canMove()){
       if(facingWest()){
        move();
        turnRight();
       }
       else{
        turnRight();
      }
     }
  }
}