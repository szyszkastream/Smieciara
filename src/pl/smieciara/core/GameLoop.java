package pl.smieciara.core;

public class GameLoop implements Runnable{
    
    private final GamePanel panel;
    private volatile boolean dziala = false;

    public GameLoop(GamePanel panel)
    {
        this.panel = panel;
    }

    public void start()
    {
        dziala = true;
        Thread watek = new Thread(this, "GameLoop");
        watek.setDaemon(true);
        watek.start();
    }

    public void stop()
    {
        dziala = false;
    }

    @Override 
    public void run()
    {
        final long krokNs = 1_000_000_000L / Config.FPS;
        long poprzedni = System.nanoTime();

        while(dziala)
        {
            long poczatekKlatki = System.nanoTime();

            double dt = (poczatekKlatki - poprzedni) / 1_000_000_000.0;
            poprzedni = poczatekKlatki;
            if(dt > Config.MAX_DT)
            {
                dt = Config.MAX_DT;
            }

            panel.aktualizuj(dt);
            panel.repaint();

            if(Config.TEST_OPOZNIENIE_MS > 0)
            {
                uspij(Config.TEST_OPOZNIENIE_MS);
            }

            long trwaloNs = System.nanoTime() - poczatekKlatki;
            long zostaloMs = (krokNs - trwaloNs) / 1_000_000L;
            if(zostaloMs > 0)
            {
                uspij(zostaloMs);
            }

        }
    }

    private void uspij(long ms)
    {
        try{
            Thread.sleep(ms);
        } catch (InterruptedException e)
        {
            dziala = false;
        }
    }





}
