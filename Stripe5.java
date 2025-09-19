import org.code.neighborhood.*;

public class Stripe5 extends PainterPlus {

public void paintStripe(String color) { // Method to Paint Stripe
  setPaint(8*8); // Calculates how much paint is needed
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