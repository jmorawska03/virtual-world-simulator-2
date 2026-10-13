package projekt.plants;

import projekt.Organizm;
import projekt.Swiat;
import java.awt.*;


public class Guarana extends Roslina  {
    private final int EXTRA_SILA = 3;

    public Guarana(int x, int y, Swiat swiat) {
        super(0, x, y, swiat, 'G', new Color(255,204, 255) );
    }

    @Override
    public boolean kolizja(Organizm inny) {
            inny.zwiekszSile(EXTRA_SILA);
            System.out.println(inny.getClass().getSimpleName() + " zwiększył siłę o 3.");
            return true;
    }
}
