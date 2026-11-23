package pl.smieciara.core;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import javax.swing.JPanel;

public class GamePanel extends JPanel{
    
    private GameState stan = GameState.GRA;

    private volatile double x = 100;
    private final double y = 300;
    private final double szerokosc = 100;
    private final double wysokosc = 100;
    private double predkosc = 200;

    private volatile double ostatniDt = 0;
    private int licznikKlatek = 0;
    private int fps = 0;
    private long ostatniPomiar = System.nanoTime();

    public GamePanel()
    {
        setPreferredSize(new Dimension(Config.SZEROKOSC, Config.WYSOKOSC));
        setBackground(new Color(200, 230, 255));
        setDoubleBuffered(true);
        setFocusable(true);
    }

    public void aktualizuj(double dt)
    {
        ostatniDt = dt;
        if(stan != GameState.GRA)
        {
            return;
        }
        x += predkosc * dt;

        if(x+szerokosc > Config.SZEROKOSC)
        {
            x = Config.SZEROKOSC - szerokosc;
            predkosc = -predkosc;
        }
        else if(x<0)
        {
            x=0;
            predkosc = -predkosc;
        }
    }

    @Override 
    protected void paintComponent(Graphics g)
    {
        super.paintComponent(g);

        g.setColor(new Color(40,140,60));
        g.fillRect((int) x, (int) y, (int) szerokosc, (int) wysokosc);

        licznikKlatek++;
        long teraz = System.nanoTime();
        if(teraz - ostatniPomiar >= 1_000_000_000L)
        {
            fps = licznikKlatek;
            licznikKlatek = 0;
            ostatniPomiar = teraz;
        }

        g.setColor(Color.BLACK);
        g.setFont(new Font("SansSerif", Font.BOLD, 16));
        g.drawString("FPS: " + fps, 10, 24);
        g.drawString(String.format("Czas klatki: %.1f ms", ostatniDt * 1000), 10, 46);
    }
}
