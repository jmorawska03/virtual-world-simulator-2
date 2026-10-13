package projekt.plants;
import projekt.Organizm;
import projekt.Swiat;

import java.awt.*;
import java.util.Random;

public abstract class Roslina extends Organizm {
    private final int PRAWD_ROZPRZESTRZENIENIA = 20;

    public Roslina(int sila, int x, int y, Swiat swiat, char symbol, Color color) {
        super(sila, 0, x, y, swiat, symbol, color);
    }

    private void rozprzestrzenianie(){
        Random rand = new Random();
        int dx = rand.nextInt(3) - 1; // -1, 0, lub 1
        int dy = rand.nextInt(3) - 1; // -1, 0, lub 1
        int nowyX = getX() + dx;
        int nowyY = getY() + dy;

        if (nowyX >= 0 && nowyX < swiat.getSzerokosc() && nowyY >= 0 && nowyY < swiat.getWysokosc() && swiat.getOrganizm(nowyX, nowyY) == null) {
            try {
                this.setWylaczonyzTury(true);
                Roslina nowaRoslina = this.getClass().getDeclaredConstructor(int.class, int.class, Swiat.class).newInstance(nowyX, nowyY, swiat);
                nowaRoslina.setWylaczonyzTury(true);
                swiat.dodajOrganizm(nowaRoslina);
                System.out.println("Rozprzestrzenienie rośliny " + nowaRoslina.getClass().getSimpleName() + " na (" + nowyX + "," + nowyY + ")");
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    @Override
    public void akcja() {
        if(Math.random() * 100 < PRAWD_ROZPRZESTRZENIENIA)
            rozprzestrzenianie();
    }

    @Override
    public boolean kolizja(Organizm inny) {
        return true;
    }

    @Override
    public void rysowanie() {
        System.out.print(getSymbol());
    }
}
