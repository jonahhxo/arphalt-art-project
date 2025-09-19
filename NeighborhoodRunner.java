import org.code.neighborhood.*;

/*
     This is essentially the 'master file'. It's where the main program runs.
     Multiple painters are created with different tasks/purposes.
     */

public class NeighborhoodRunner {
  public static void main(String[] args) {
    Bg a = new Bg(); // Painter for the Background
    a.paintBg("white"); // White Background

    Stripe1 b = new Stripe1(); // Painter for the First Stripe
    b.paintStripe("red"); // Red Stripe

    Stripe2 c = new Stripe2(); // Painter for the Second Stripe
    c.paintStripe("orange"); // Orange Stripe

    Stripe3 d = new Stripe3(); // Painter for the Third Stripe
    d.paintStripe("yellow"); // Yellow Stripe

     Stripe4 e = new Stripe4(); // Painter for the Fourth Stripe
    e.paintStripe("green"); // Green Stripe

    Stripe5 f = new Stripe5(); // Painter for the Fifth Stripe
    f.paintStripe("blue"); // Blue Stripe

     Stripe6 g = new Stripe6(); // Painter for the Sixth Stripe
    g.paintStripe("purple"); // Purple Stripe


    frame i = new frame(); // Painter for the Border/Fra,e
    i.makeFrame("black"); // Black Frame
    
  }
}