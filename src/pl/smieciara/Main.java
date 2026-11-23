package pl.smieciara;

import java.awt.Color;
import java.awt.Dimension;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;

import pl.smieciara.core.GameLoop;
import pl.smieciara.core.GamePanel;



public class Main {
    

    public static void main(String[] args) {
        SwingUtilities.invokeLater(Main::utworzOkno);
    }

    private static void utworzOkno()
    {
        JFrame okno = new JFrame("Śmieciara");
        okno.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        okno.setResizable(false);

        GamePanel panel = new GamePanel();
        okno.add(panel);

        okno.pack();
        okno.setLocationRelativeTo(null);
        okno.setVisible(true);
        panel.requestFocusInWindow();

        new GameLoop(panel).start();
    }
}
