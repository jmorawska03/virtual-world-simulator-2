package projekt.plants;
import projekt.animals.Zwierze;

import projekt.*;
import java.awt.*;

public class BarszczSosnowskiego extends Roslina {
    private final int POZYCJA = 1;
    public BarszczSosnowskiego(int x, int y, Swiat swiat) {
        super(10, x, y, swiat, 'B', new Color(189,48, 48));
    }

    @Override
    public void akcja() {
        int[][] sasiedniePozycje = {{x - POZYCJA, y - POZYCJA}, {x, y - POZYCJA}, {x + POZYCJA, y - POZYCJA}, {x - POZYCJA, y}, {x + POZYCJA, y},
            {x - POZYCJA, y + POZYCJA}, {x, y + POZYCJA}, {x + POZYCJA, y + POZYCJA}};

        for (int[] pozycja : sasiedniePozycje) {
            int sasiedniX = pozycja[0];
            int sasiedniY = pozycja[1];
            if (sasiedniX >= 0 && sasiedniX < swiat.getSzerokosc() && sasiedniY >= 0 && sasiedniY < swiat.getWysokosc()) {
                Organizm sasiedniOrganizm = swiat.getOrganizm(sasiedniX, sasiedniY);
                if (sasiedniOrganizm instanceof Zwierze) {
                    System.out.println("Barszcz Sosnowskiego zabił swojego sąsiada " + sasiedniOrganizm.getClass().getSimpleName() + " na (" + sasiedniX + "," + sasiedniY + ")");
                    swiat.usunOrganizm(sasiedniOrganizm);
                }
            }
        }
        super.akcja();
    }

    @Override
    public boolean kolizja(Organizm inny) {
            System.out.println(inny.getClass().getSimpleName() + " zginął.");
            swiat.usunOrganizm(inny);
            return true;
    }
}
