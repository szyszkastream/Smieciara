package pl.smieciara.ui;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics2D;
import pl.smieciara.core.Config;
import pl.smieciara.util.Tekst;

public class InfoOverlay {
    private static final String[] LINIE = 
    {
        "Gra edukacyjna o segregacji odpadow.",
        "",
        "Autor: Zofia Bednarska",
        "Wersja 0.2",
        "",
        "Menu otwierasz klawiszem ESC lub przyciskiem MENU.",
        "W menu wybierasz strzalkami i Enterem lub myszką."
    };

    public void rysuj(Graphics2D g)
    {
        g.setColor(new Color(0, 0, 160));
        g.fillRect(0, Config.PASEK_WYSOKOSC, Config.SZEROKOSC, Config.WYSOKOSC - Config.PASEK_WYSOKOSC);

        int szerokosc = 780;
        int wysokosc = 440;
        int x = (Config.SZEROKOSC - szerokosc) / 2;
        int y = 140;

        g.setColor(new Color(250, 250, 250));
        g.fillRoundRect(x, y, szerokosc, wysokosc, 30, 30);
        g.setColor(Color.BLACK);
        g.setStroke(new BasicStroke(4));
        g.drawRoundRect(x, y, szerokosc, wysokosc, 30, 30);
        g.setStroke(new BasicStroke(1));

        int srodek = Config.SZEROKOSC / 2;

        g.setFont(new Font("SansSerif", Font.BOLD, 40));
        Tekst. wysrodkuj(g, "Śmieciara", srodek, y + 70);

        g.setFont(new Font("SansSerif", Font.PLAIN, 24));
        for(int i = 0; i < LINIE.length; i++)
        {
            Tekst.wysrodkuj(g, LINIE[i], srodek, y + 130 + i * 38);
        }

        g.setFont(new Font("SansSerif", Font.BOLD, 20));
        Tekst.wysrodkuj(g, "ESC, ENTER lub kliknięcie: powrót", srodek,  y + wysokosc - 24);
    }
}
