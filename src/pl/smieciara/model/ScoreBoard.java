package pl.smieciara.model;

public class ScoreBoard {
    private volatile int punkty = 0;

    public void dodaj(int ile)
    {
        punkty += ile;
    }

    public void reset()
    {
        punkty = 0;
    }

    public int getPunkty()
    {
        return punkty;
    }
}
