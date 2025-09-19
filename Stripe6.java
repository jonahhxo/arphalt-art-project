import org.code.neighborhood.*;

public class Stripe6 extends PainterPlus {

public void paintStripe(String color) { // Method to paint stripe
  setPaint(8*8); // Calculates how much paint is needed
  move();
  move();
  move();
  move();
   move();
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