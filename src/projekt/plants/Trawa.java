package projekt.plants;
import projekt.Swiat;

import java.awt.*;

public class Trawa extends Roslina  {
    public Trawa(int x, int y, Swiat swiat) {
        super(0, x, y, swiat, 'T', new Color(0,255, 0));
    }
}
