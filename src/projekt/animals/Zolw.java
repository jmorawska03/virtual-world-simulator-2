package projekt.animals;
import projekt.Organizm;
import projekt.Swiat;

import java.awt.*;


public class Zolw extends Zwierze {
    private final int ZMIANA_POLOZENIA = 25;
    private final int NAPASTNIK_SILA = 5;

    public Zolw(int x, int y, Swiat swiat) {
        super(2, 1, x, y, swiat, 'Z', new Color(127,0, 255));
    }

    @Override
    public void akcja() {
        if (Math.random() * 100 < ZMIANA_POLOZENIA)
            super.akcja();
    }

    @Override
    public boolean czyOdbil(Organizm inny) {
        if(inny == this)
            return false;
        if(inny.getSila() < NAPASTNIK_SILA){
            System.out.println("Żółw odbił atak " + inny.getClass().getSimpleName());
            return true;
        }
        return false;
    }
}


