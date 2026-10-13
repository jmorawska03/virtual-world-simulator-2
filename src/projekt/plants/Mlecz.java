package projekt.plants;
import projekt.Swiat;
import java.awt.*;

public class Mlecz extends Roslina {
    private final int PROBY_ROZPRZESTRZENIANIA = 3;

    public Mlecz(int x, int y, Swiat swiat) {
        super(0, x, y, swiat, 'M', new Color(255,255, 0));
    }

    @Override
    public void akcja() {
        for (int i = 0; i < PROBY_ROZPRZESTRZENIANIA; i++)
            super.akcja();
    }
}
