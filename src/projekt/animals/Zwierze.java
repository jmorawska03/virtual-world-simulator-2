package projekt.animals;
import projekt.Organizm;
import projekt.Swiat;
import projekt.plants.Roslina;

import java.awt.*;
import java.util.Random;

public abstract class Zwierze extends Organizm {
    public Zwierze(int sila, int inicjatywa, int x, int y, Swiat swiat, char symbol, Color color) {
        super(sila, inicjatywa, x, y, swiat, symbol, color);
    }

    @Override
    public void akcja() {
        Random rand = new Random();
        int dx = rand.nextInt(3) - 1; // -1, 0, lub 1
        int dy = rand.nextInt(3) - 1; // -1, 0, lub 1

        int nowyX = getX() + dx;
        int nowyY = getY() + dy;

        if (nowyX >= 0 && nowyX < swiat.getSzerokosc() && nowyY >= 0 && nowyY < swiat.getWysokosc()) {
            Organizm cel = swiat.getOrganizm(nowyX, nowyY);
            if (cel != null)
                kolizja(cel);
            else {
                setX(nowyX);
                setY(nowyY);
            }
        }
    }

    @Override
    public boolean kolizja(Organizm inny) {
        if (this == inny) return false;
        if (inny instanceof Zwierze) {
            if (inny.getClass() == this.getClass()) {
                rozmnazanie(inny);
                return false;
            }
            atak(inny, this);
            return false;
        }
        else if (inny instanceof Roslina)
        zjadanie(inny);
        return false;
    }

    protected void rozmnazanie(Organizm inny) {
        Random rand = new Random();
        int nowyX = getX() + rand.nextInt(3) - 1;
        int nowyY = getY() + rand.nextInt(3) - 1;

        if (nowyX >= 0 && nowyX < swiat.getSzerokosc() && nowyY >= 0 && nowyY < swiat.getWysokosc() && swiat.getOrganizm(nowyX, nowyY) == null) {
            try {
                this.setWylaczonyzTury(true);
                inny.setWylaczonyzTury(true);
                Zwierze nowy = this.getClass().getDeclaredConstructor(int.class, int.class, Swiat.class).newInstance(nowyX, nowyY, swiat);
                nowy.setWylaczonyzTury(true);
                swiat.dodajOrganizm(nowy);
                System.out.println("Rozmnażanie: " + this.getClass().getSimpleName() + " na (" + nowyX + "," + nowyY + ")");
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    protected void atak(Organizm inny, Organizm ten) {
        if (((Zwierze) inny).czyOdbil(this))
            return;
        if (this.sila > inny.getSila()) {
            this.setX(inny.getX());
            this.setY(inny.getY());
            System.out.println(this.getClass().getSimpleName() + " zabił " + inny.getClass().getSimpleName() + " na (" + inny.getX() + "," + inny.getY() + ")");
            swiat.usunOrganizm(inny);
        }
        else if (this.sila < inny.getSila()) {
            inny.setX(this.getX());
            inny.setY(this.getY());
            System.out.println(inny.getClass().getSimpleName() + " zabił " + this.getClass().getSimpleName() + " na (" + this.x + "," + this.y + ")");
            swiat.usunOrganizm(this);
        } 
        else {
            if (this.wiek > inny.getWiek()) {
                this.setX(inny.getX());
                this.setY(inny.getY());
                System.out.println(this.getClass().getSimpleName() + " zabił " + inny.getClass().getSimpleName() + " na (" + inny.getX() + "," + inny.getY() + ")");
                swiat.usunOrganizm(inny);
            }
            else {
                inny.setX(this.getX());
                inny.setY(this.getY());
                System.out.println(inny.getClass().getSimpleName() + " zabił " + this.getClass().getSimpleName() + " na (" + this.x + "," + this.y + ")");
                swiat.usunOrganizm(this);
            }
        }
    }

    private void zjadanie(Organizm inny){
        this.setX(inny.getX());
        this.setY(inny.getY());
        System.out.println(this.getClass().getSimpleName() + " zjada " + inny.getClass().getSimpleName() + " na (" + inny.getX() + "," + this.getY() + ")");
        if (inny.kolizja(this))
            swiat.usunOrganizm(inny);
    }

    public boolean czyOdbil(Organizm inny) {
        return false;
    }

    public void rysowanie() {
        System.out.print(getSymbol());
    }
}


