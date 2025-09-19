import org.code.neighborhood.*;

 /*
     This class is for the Background Part
     It takes ONE argument, the color
     It also specifically calculates how much paint is needed for the background then breaks the loop once it can
     no longer move
     It also uses selection to move in a specific way based on the direction the painter is facing
     */
public class Bg extends PainterPlus {
  public void paintBg(String color) { // Paints the background in the given color
    setPaint(8*8); // Calculates how much paint is needed for the grid, 8 x 8 grid
      while (canMove() || isFacingSouth()) { // Loop &C checks if painter canMove OR isFacingSouth
      while (canMove()) {
        paint(color);
        move();
      }
      paint(color); 

      if (isFacingEast()) { // Checks if painter is facing east then turns right then checks if the painter can move after
        turnRight();
        if (canMove()) {
          move();
          turnRight();
        }
      } else if (isFacingWest()) {
        turnLeft();
        if (canMove()) {
          move();
          turnLeft();
        } else {
         break; // Breaks if can no longer move
        }
      } 
    }
  }
}
