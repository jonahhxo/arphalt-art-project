import org.code.neighborhood.*;

 /*
      This class is for the frame, outer color of the final artwork.
      With how it's setup, the frame is the very last thing created.
      This is made assuming the painter starts at (0,0) facing east
      While the painter can move, it will move. If it can't, it will turnRight then move.
      When the paint runs out (it's specifically calculated), the loop breaks/ends.
     */

public class frame extends PainterPlus {
  public void makeFrame(String color) { // method to make frame, takes in color input
    setPaint(8*4); // Sets the amount of paint required needed for the frame/border
    while (canMove()) { // Paints color and moves one space
      paint(color); 
      move();
    if (!canMove()) { // Checks if painter can move, if not, paints then turns right
      paint(color);
      turnRight();
    }
    if (!hasPaint()) {
      break; // Breaks loop if no more paint left (at the end)
    }
    }
  }
}