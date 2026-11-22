package pl.smieciara;

import java.awt.Color;
import java.awt.Dimension;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;



public class Main {
    

    public static void main(String[] args) {
        SwingUtilities.invokeLater(Main::utworzOkno);
    }

    private static void utworzOkno()
    {
        JFrame okno = new JFrame("Śmieciara");
        okno.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        okno.setResizable(false);

        JPanel panel = new JPanel();
        panel.setPreferredSize(new Dimension(1280,720));
        panel.setBackground(new Color(200, 230, 255));
        okno.add(panel);

        okno.pack();
        okno.setLocationRelativeTo(null);
        okno.setVisible(true);
    }
}
