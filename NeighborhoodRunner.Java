import org.code.neighborhood.*;

public class NeighborhoodRunner {
  public static void main(String[] args) {

    BackgroundPainter ari = new BackgroundPainter();
    ari.paintBackground("DarkOrchid");

    MickeyEarsPainter gia = new MickeyEarsPainter();
    gia.paintEars();

    MickeyBasePainter divya = new MickeyBasePainter();
    divya.paintBase();

    MickeyPantsPainter gibelly = new MickeyPantsPainter();
    gibelly.paintPants();

    MickeyButtonPainter gigi = new MickeyButtonPainter();
    gigi.paintButton();
    
  }
}