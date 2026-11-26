package pl.smieciara.core;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.JPanel;
import pl.smieciara.model.ScoreBoard;
import pl.smieciara.ui.Hud;
import pl.smieciara.ui.InfoOverlay;
import pl.smieciara.ui.MenuOverlay;

public class GamePanel extends JPanel{
    
    private volatile GameState stan = GameState.GRA;

    private final ScoreBoard punkty = new ScoreBoard();
    private final Hud hud = new Hud();
    private final MenuOverlay menu = new MenuOverlay();
    private final InfoOverlay info = new InfoOverlay();
    private boolean przyciskNajechany = false;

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
        ustawWejscie();
    }

    private void ustawWejscie()
    {
        addKeyListener(new KeyAdapter()
        {
            @Override 
            public void keyPressed(KeyEvent e)
            {
                obsluzKlawisz(e.getKeyCode());
            }
        });
        MouseAdapter mysz = new MouseAdapter() {
            @Override 
            public void mouseMoved(MouseEvent e)
            {
                obsluzRuch(e.getX(), e.getY());
            }

            @Override 
            public void mousePressed(MouseEvent e)
            {
                requestFocusInWindow();
                obsluzKlik(e.getX(), e.getY());
            }
        };
        addMouseListener(mysz);
        addMouseMotionListener(mysz);
    }

    private void obsluzKlawisz(int kod)
    {
        switch (stan) {
            case GRA:
                if (kod == KeyEvent.VK_ESCAPE){otworzMenu();}
                break;
            case PAUZA:
                if(kod == KeyEvent.VK_ESCAPE){stan=GameState.GRA;}
                else if(kod == KeyEvent.VK_UP){menu.wGore();}
                else if(kod == KeyEvent.VK_DOWN){menu.wDol();}
                else if(kod == KeyEvent.VK_ENTER || kod == KeyEvent.VK_SPACE){wykonaj(menu.getZaznaczone());}
                break;   
            case INFO:
                if(kod == KeyEvent.VK_ENTER || kod == KeyEvent.VK_SPACE || kod == KeyEvent.VK_ESCAPE){stan = GameState.PAUZA;}
                break;  
            default:
                break;
        }
    }

    private void obsluzRuch(int mx, int my)
    {
        przyciskNajechany = Hud.PRZYCISK_MENU.contains(mx,my);
        if(stan == GameState.PAUZA)
        {
            int i = menu.pozycjaPod(mx, my);
            if(i >= 0)
            {
                menu.ustawZaznaczenie(i);
            }
        }
    }

    private void obsluzKlik(int mx, int my)
    {
        boolean wPrzycisku = Hud.PRZYCISK_MENU.contains(mx, my);
        switch (stan) {
            case GRA:
                if(wPrzycisku){otworzMenu();}
                break;
            case PAUZA:
                int i = menu.pozycjaPod(mx, my);
                if(i >= 0){wykonaj(i);}
                else if(wPrzycisku){stan = GameState.GRA;}
                break;
            case INFO:
                stan = GameState.PAUZA;
                break;
            default:
                break;
        }
    }

    private void otworzMenu()
    {
        menu.resetuj();
        stan = GameState.PAUZA;
    }

    private void wykonaj(int pozycja)
    {
        switch (pozycja) {
            case MenuOverlay.POZ_WZNOW:
                stan = GameState.GRA; 
                break;
            case MenuOverlay.POZ_RESTART:
                restart(); 
                break;
            case MenuOverlay.POZ_INFORMACJE:
                stan = GameState.INFO; 
                break;
            case MenuOverlay.POZ_ZAKONCZ:
                System.exit(0);
                break;
            default:
                break;
        }
    }

    private void restart()
    {
        x = 100;
        predkosc = 200;
        punkty.reset();
        stan = GameState.GRA;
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
            punkty.dodaj(10);
        }
        else if(x<0)
        {
            x=0;
            predkosc = -predkosc;
            punkty.dodaj(10);
        }
    }

    @Override 
    protected void paintComponent(Graphics g)
    {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);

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
        g.drawString("FPS: " + fps, 10, Config.PASEK_WYSOKOSC + 24);
        g.drawString(String.format("Czas klatki: %.1f ms", ostatniDt * 1000), 10, Config.PASEK_WYSOKOSC + 46);

        hud.rysuj(g2, punkty.getPunkty(), przyciskNajechany);

        if(stan == GameState.PAUZA){menu.rysuj(g2);}
        else if(stan == GameState.INFO){info.rysuj(g2);}
    }
}
