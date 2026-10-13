package projekt.animals;
import projekt.Organizm;
import projekt.Swiat;
import java.awt.*;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.PrintWriter;

public class Czlowiek extends Zwierze  {
    private int turyUmiejetnosci;
    private int cooldown;
    private  int nowyX, nowyY;
    private boolean umiejetnoscAktywna;
    private final int CZAS_ULT = 5;
    private final int POZYCJA = 1;

    public Czlowiek(int x, int y, Swiat swiat) {
        super(5, 4, x, y, swiat, 'C', new Color(255,0, 127));
        this.umiejetnoscAktywna = false;
        this.turyUmiejetnosci = 0;
        this.cooldown = 0;
        nowyX = x;
        nowyY = y;
    }

    @Override
    public void akcja() {
        Organizm cel = swiat.getOrganizm(nowyX, nowyY);
        if (cel != null)
            kolizja(cel);
        else {
            setX(nowyX);
            setY(nowyY);
        }

        if (umiejetnoscAktywna) {
            turyUmiejetnosci++;
            if (turyUmiejetnosci >  CZAS_ULT) {
                umiejetnoscAktywna = false;
                cooldown =  CZAS_ULT;
                System.out.println("Umiejętność Całopalenie została dezaktywowana. Kolejna aktywacja będzie możliwa za 5 tur.");
            }
            else
               calopalenie();
        }
        if (cooldown > 0)
            cooldown--;
    }

    private void calopalenie(){
        int[][] sasiedniePozycje = { {x - POZYCJA, y - POZYCJA}, {x, y - POZYCJA}, {x + POZYCJA, y - POZYCJA}, {x - POZYCJA, y}, {x + POZYCJA, y}, {x - POZYCJA, y + POZYCJA}, {x, y + POZYCJA}, {x + POZYCJA, y + POZYCJA} };

        for (int[] pozycja : sasiedniePozycje) {
            int sasiedniX = pozycja[0];
            int sasiedniY = pozycja[1];
            if (sasiedniX >= 0 && sasiedniX < swiat.getSzerokosc() && sasiedniY >= 0 && sasiedniY < swiat.getWysokosc()) {
                Organizm sasiedniOrganizm = swiat.getOrganizm(sasiedniX, sasiedniY);
                if (sasiedniOrganizm != null && !(sasiedniOrganizm instanceof Czlowiek)) {
                    System.out.println("Człowiek zniszczył " + sasiedniOrganizm.getClass().getSimpleName() + " na (" + sasiedniX + "," + sasiedniY + ")");
                    swiat.usunOrganizm(sasiedniOrganizm);
                }
            }
        }
    }

    public void aktywujUmiejetnosc() {
        if (cooldown == 0) {
            umiejetnoscAktywna = true;
            turyUmiejetnosci = 0;
            System.out.println("Umiejętność Całopalenie została aktywowana na 5 tur.");
        } else {
            System.out.println("Umiejętność Całopalenie jest w trakcie cooldownu. Pozostało " + cooldown + " tur.");
        }
    }

    public int getTuryUmiejetnosci() {
        return turyUmiejetnosci;
    }

    public int getCooldown() {
        return cooldown;
    }

    public boolean isUmiejetnoscAktywna() {
        return umiejetnoscAktywna;
    }

    public void setNowyX(int nowyX) {
        this.nowyX = nowyX;
    }

    public void setNowyY(int nowyY) {
        this.nowyY = nowyY;
    }

    @Override
    public void save(PrintWriter writer) {
        super.save(writer);
        writer.println(nowyX);
        writer.println(nowyY);
        writer.println(cooldown);
        writer.println(umiejetnoscAktywna);
        writer.println(turyUmiejetnosci);
    }

    @Override
    public void load(BufferedReader reader) throws IOException {
        super.load(reader);
        nowyX = Integer.parseInt(reader.readLine());
        nowyY = Integer.parseInt(reader.readLine());
        cooldown = Integer.parseInt(reader.readLine());
        umiejetnoscAktywna=Boolean.parseBoolean(reader.readLine());
        turyUmiejetnosci = Integer.parseInt(reader.readLine());

    }
}
