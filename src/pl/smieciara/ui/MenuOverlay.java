package pl.smieciara.ui;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics2D;
import java.awt.Rectangle;

import javax.print.attribute.standard.MediaSize.NA;

import pl.smieciara.core.Config;
import pl.smieciara.util.Tekst;


public class MenuOverlay {
    public static final int POZ_WZNOW = 0;
    public static final int POZ_RESTART = 1;
    public static final int POZ_INFORMACJE = 2;
    public static final int POZ_ZAKONCZ = 3;

    private static final String[] NAPISY = {"Wznów", "Zacznij od nowa", "Informacje", "Zakoncz"};

    private final Rectangle[] pola = new Rectangle[NAPISY.length];
    private int zaznaczone = 0;
    
    public MenuOverlay()
    {
        int szerokosc = 400;
        int wysokosc = 60;
        int odstep = 14;
        int x = (Config.SZEROKOSC - szerokosc) / 2;
        int start = 230;
        for(int i = 0; i<pola.length; i++)
        {
            pola[i] = new Rectangle(x, start + i*(wysokosc + odstep), szerokosc, wysokosc);
        }
    }


    public void resetuj()
    {
        zaznaczone = 0;
    }

    public void wGore()
    {
        zaznaczone = (zaznaczone - 1 + NAPISY.length) % NAPISY.length;
    }

    public void wDol()
    {
        zaznaczone = (zaznaczone + 1) % NAPISY.length;
    }

    public int getZaznaczone()
    {
        return zaznaczone;
    }

    public void ustawZaznaczenie(int indeks)
    {
        zaznaczone = indeks;
    }

    public int pozycjaPod(int mx, int my)
    {
        for(int i = 0; i<pola.length; i++)
        {
            if(pola[i].contains(mx, my)){return i;}
        }
        return -1;
    }

    public void rysuj(Graphics2D g)
    {
        g.setColor(new Color(0, 0, 0, 160));
        g.fillRect(0, Config.PASEK_WYSOKOSC, Config.SZEROKOSC, Config.WYSOKOSC - Config.PASEK_WYSOKOSC);

        g.setColor(Color.WHITE);
        g.setFont(new Font("SansSerif", Font.BOLD, 48));
        Tekst.wysrodkuj(g, "Pauza", Config.SZEROKOSC/2, 160);

        g.setFont(new Font("SansSerif", Font.BOLD, 28));

        for(int i = 0; i<pola.length; i++)
        {
            Rectangle p = pola[i];
            boolean wybrane = (i==zaznaczone);

            g.setColor(wybrane ? new Color(255, 200, 60) : new Color(240, 240, 240));
            g.fillRoundRect(p.x, p.y, p.width, p.height, 20, 20);

            g.setColor(Color.BLACK);
            g.setStroke(new BasicStroke(wybrane ? 5 : 1));
            g.drawRoundRect(p.x, p.y, p.width, p.height, 20, 20);
            g.setStroke(new BasicStroke(1));

            Tekst.wysrodkuj(g, NAPISY[i], p.x + p.width/2, p.y + 40);
        }

        g.setColor(Color.WHITE);
        g.setFont(new Font("SansSerif", Font.PLAIN, 20));
        Tekst.wysrodkuj(g, "Strzałki: wybór    Enter: zatwierdź    Esc: wróć do gry", Config.SZEROKOSC/2, 600);
    }
}
