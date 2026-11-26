package pl.smieciara.ui;

import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics2D;
import java.awt.Rectangle;


import pl.smieciara.core.Config;

public class Hud {
    public static final Rectangle PRZYCISK_MENU = new Rectangle(Config.SZEROKOSC - 200, 6, 190, 36);

    public void rysuj(Graphics2D g, int punkty, boolean przyciskNajechany)
    {
        g.setColor(new Color(40,50,70));
        g.fillRect(0, 0, Config.SZEROKOSC, Config.PASEK_WYSOKOSC);

        g.setColor(Color.WHITE);
        g.setFont(new Font("SansSerif", Font.BOLD, 26));
        g.drawString("Wynik: " + punkty, 16, 34);

        Rectangle p = PRZYCISK_MENU;
        g.setColor(przyciskNajechany ? new Color(255, 200, 60) : new Color(240, 240, 240));
        g.fillRoundRect(p.x, p.y, p.width, p.height, 16, 16);
        g.setColor(Color.BLACK);
        g.drawRoundRect(p.x, p.y, p.width, p.height, 16, 16);

        for(int i = 0; i<3; i++)
        {
            g.fillRect(p.x + 12, p.y + 9 + i*8, 22, 4);
        }

        g.setFont(new Font("SansSerif", Font.BOLD, 20));
        g.drawString("Menu (Esc)", p.x + 48, p.y + 25);
    }
}
