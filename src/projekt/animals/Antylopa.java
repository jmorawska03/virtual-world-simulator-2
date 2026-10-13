package projekt.animals;
import projekt.Organizm;
import projekt.Swiat;
import java.awt.*;
import java.util.Random;

public class Antylopa extends Zwierze{
    private final int SZANSA_UCIECZKA = 50;

    public Antylopa(int x, int y, Swiat swiat) {
        super(4, 4, x, y, swiat, 'A', new Color(130,51, 0));
    }

    @Override
    public void akcja() {
        super.akcja();
        super.akcja();
    }

    @Override
    public void atak(Organizm inny, Organizm ten) {
        if(sprobujUcieczki())
            return;
        super.atak(inny, ten);
    }

    public boolean sprobujUcieczki() {
        Random rand = new Random();
        if (rand.nextInt(100) < SZANSA_UCIECZKA) {
            int nowyX = getX() + rand.nextInt(3) - 1;
            int nowyY = getY() + rand.nextInt(3) - 1;

            if (nowyX >= 0 && nowyX < swiat.getSzerokosc() && nowyY >= 0 && nowyY < swiat.getWysokosc() && swiat.getOrganizm(nowyX, nowyY) == null) {
                System.out.println("Antylopa uciekła na (" + nowyX + "," + nowyY + ")");
                return true;
            }
        }
        return false;
    }
}

