import org.code.neighborhood.*;

 /*
    This is the class for the first stripe. Calculates how paint is needed for the first vertical row.
    Has one method, the paintStripe, takes in one input, the color.
     */

public class Stripe1 extends PainterPlus {

public void paintStripe(String color) { // Method to Paint Stripe
  setPaint(8*8); // Calculates how much paint is needed
  move();
  turnRight();
  
  while (canMove()) { // Loop to paint row
    paint(color);
    move();
    if (!canMove()) {
      paint(color);
    }
  }
}
  
}