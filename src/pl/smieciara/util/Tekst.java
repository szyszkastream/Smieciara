package pl.smieciara.util;
import java.awt.Graphics2D;

public class Tekst {
    private Tekst(){}

    public static void wysrodkuj(Graphics2D g, String tekst, int xSrodek, int yLinii)
    {
        int szerokosc = g.getFontMetrics().stringWidth(tekst);
        g.drawString(tekst, xSrodek - szerokosc/2, yLinii);
    }
    
}
