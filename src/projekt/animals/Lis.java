package projekt.animals;
import projekt.Swiat;
import java.awt.*;
import java.util.Random;

public class Lis extends Zwierze  {
    public Lis(int x, int y, Swiat swiat) {
        super(3, 7, x, y, swiat, 'L', new Color(255,85, 0));
    }

    @Override
    public void akcja() {
        Random rand = new Random();
        int dx, dy;
        int nowyX, nowyY;

        do {
            dx = rand.nextInt(3) - 1;
            dy = rand.nextInt(3) - 1;

            nowyX = getX() + dx;
            nowyY = getY() + dy;
        } while ((nowyX < 0 || nowyX >= swiat.getSzerokosc() || nowyY < 0 || nowyY >= swiat.getWysokosc()) || (swiat.getOrganizm(nowyX, nowyY) != null && swiat.getOrganizm(nowyX, nowyY).getSila() > this.sila));
        super.akcja();
    }
}