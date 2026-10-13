package projekt.view;
import projekt.animals.Czlowiek;
import projekt.Swiat;

import java.awt.*;
import java.awt.event.AWTEventListener;
import java.awt.event.KeyEvent;

public class KlikKlawiatura implements AWTEventListener {
    private final Swiat swiat;
    public KlikKlawiatura(Swiat swiat) {
        this.swiat = swiat;
    }

    @Override
    public void eventDispatched(AWTEvent event) {
        Czlowiek czlowiek = swiat.getCzlowiek();
        if (czlowiek == null) return;
        int nowyX = czlowiek.getX();
        int nowyY = czlowiek.getY();

        if (event instanceof KeyEvent) {
            KeyEvent keyEvent = (KeyEvent) event;
            if(keyEvent.getID() == KeyEvent.KEY_PRESSED) {
                if (keyEvent.getKeyCode() == KeyEvent.VK_UP)
                    nowyY--;
                else if (keyEvent.getKeyCode() == KeyEvent.VK_DOWN)
                    nowyY++;
                else if (keyEvent.getKeyCode() == KeyEvent.VK_RIGHT)
                    nowyX++;
                else if (keyEvent.getKeyCode() == KeyEvent.VK_LEFT)
                    nowyX--;

                if (nowyX >= 0 && nowyX < czlowiek.getSwiat().getSzerokosc() && nowyY >= 0 && nowyY <czlowiek.getSwiat().getWysokosc()) {
                    czlowiek.setNowyX(nowyX);
                    czlowiek.setNowyY(nowyY);
                }
            }
        }
    }
}
