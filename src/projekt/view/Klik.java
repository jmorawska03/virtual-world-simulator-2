package projekt.view;
import projekt.*;
import projekt.animals.*;
import projekt.plants.*;

import javax.swing.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class Klik extends MouseAdapter {
    private final Swiat swiat;
    private final JPanel panel;
    private final int SIZE = 30;

    public Klik(Swiat swiat, JPanel panel) {
        this.swiat = swiat;
        this.panel = panel;
    }

    @Override
    public void mouseClicked(MouseEvent e) {
        int x = e.getX() / SIZE;
        int y = e.getY() / SIZE;
        if (x < swiat.getSzerokosc() && y < swiat.getWysokosc() && swiat.getOrganizm(x, y) == null) {
            String[] options = {"Wilk", "Owca", "Lis", "Żółw", "Antylopa", "Trawa", "Mlecz", "Guarana", "WilczeJagody", "BarszczSosnowskiego"};
            String wybor = (String) JOptionPane.showInputDialog(null, "Wybierz organizm", "Dodawanie organizmu", JOptionPane.PLAIN_MESSAGE, null, options, options[0]);
            if (wybor != null) {
                Organizm nowyOrganizm = null;
                switch (wybor) {
                    case "Wilk": nowyOrganizm = new Wilk(x, y, swiat); break;
                    case "Owca": nowyOrganizm = new Owca(x, y, swiat); break;
                    case "Lis": nowyOrganizm = new Lis(x, y, swiat); break;
                    case "Żółw": nowyOrganizm = new Zolw(x, y, swiat); break;
                    case "Antylopa": nowyOrganizm = new Antylopa(x, y, swiat); break;
                    case "Trawa": nowyOrganizm = new Trawa(x, y, swiat); break;
                    case "Mlecz": nowyOrganizm = new Mlecz(x, y, swiat); break;
                    case "Guarana": nowyOrganizm = new Guarana(x, y, swiat); break;
                    case "WilczeJagody": nowyOrganizm = new WilczeJagody(x, y, swiat); break;
                    case "BarszczSosnowskiego": nowyOrganizm = new BarszczSosnowskiego(x, y, swiat); break;
                }
                if (nowyOrganizm != null) {
                    swiat.dodajOrganizm(nowyOrganizm);
                    panel.repaint();
                }
            }
        }
    }
}
