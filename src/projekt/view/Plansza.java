package projekt.view;

import projekt.*;
import projekt.animals.Czlowiek;

import javax.swing.*;
import java.awt.*;

public class Plansza extends JPanel {
    private Swiat swiat;
    private final int SIZE = 30;

    public Plansza(Swiat swiat) {
        this.swiat = swiat;
        this.addMouseListener(new Klik(swiat, this));
        Toolkit.getDefaultToolkit().addAWTEventListener(new KlikKlawiatura(swiat), AWTEvent.KEY_EVENT_MASK);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        rysujSwiat(g);
    }

    private void rysujSwiat(Graphics g) {
        int szerokosc = swiat.getSzerokosc();
        int wysokosc = swiat.getWysokosc();

        g.setColor(Color.LIGHT_GRAY);
        for (int y = 0; y <= wysokosc; y++)
            g.drawLine(0, y * SIZE, szerokosc * SIZE, y * SIZE);
        for (int x = 0; x <= szerokosc; x++)
            g.drawLine(x * SIZE, 0, x * SIZE, wysokosc * SIZE);

        swiat.getOrganizmy().forEach(organizm->{
            g.setColor(organizm.getKolor());
            int x = organizm.getX();
            int y = organizm.getY();
            g.fillRect(x * SIZE, y * SIZE, SIZE, SIZE);
            int posX = x * SIZE + SIZE / 2 - g.getFontMetrics().stringWidth(organizm.getSymbol() + "") / 2;
            int posY = y * SIZE + SIZE / 2 + g.getFontMetrics().getAscent() / 2;
            g.setColor(new Color(0,0,0));
            g.drawString(organizm.getSymbol()+"", posX, posY);
        });
    }
}


