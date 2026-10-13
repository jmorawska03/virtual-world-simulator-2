package projekt;
import projekt.animals.*;
import projekt.plants.*;

import java.io.*;
import java.util.*;

public class Swiat implements Save {
    private int szerokosc, wysokosc;
    private int tura;
    private Czlowiek czlowiek;
    private Organizm[][] plansza;
    private List<Organizm> organizmy = new ArrayList<>();
    private List<Organizm> doUsuniecia = new ArrayList<>();

    public Swiat() {}

    public Swiat(int szerokosc, int wysokosc) {
        this.szerokosc = szerokosc;
        this.wysokosc = wysokosc;
        this.plansza = new Organizm[szerokosc][wysokosc];
        tura = 0;
    }

    public void dodajOrganizm(Organizm organizm) {
        if (organizm instanceof Czlowiek)
            czlowiek = (Czlowiek) organizm;
        organizmy.add(organizm);
        plansza[organizm.getX()][organizm.getY()] = organizm;
    }

    public void usunOrganizm(Organizm organizm) {
        doUsuniecia.add(organizm);
        plansza[organizm.getX()][organizm.getY()] = null;
        if(organizm instanceof Czlowiek)
            czlowiek = null;
    }

    public void wykonajTure() {
        plansza = new Organizm[getSzerokosc()][getWysokosc()];
        List<Organizm> doDodania = new ArrayList<>();

        for(Organizm o : organizmy)
            plansza[o.getX()][o.getY()] = o;

        tura++;

        organizmy.sort(Comparator.comparingInt(Organizm::getInicjatywa).thenComparingInt(Organizm::getWiek).reversed());

        for (int i = 0; i < organizmy.size(); i++) {
            Organizm organizm = organizmy.get(i);
            int oldX = organizm.getX();
            int oldY = organizm.getY();
            if (!organizm.getWylaczonyzTury())
                organizm.akcja();
            plansza[oldX][oldY] = null;
            plansza[organizm.getX()][organizm.getY()] = organizm;
        }

        for (Organizm organizm : doUsuniecia) {
            plansza[organizm.getX()][organizm.getY()] = null;
            organizmy.remove(organizm);
        }
        doUsuniecia.clear();

        for (Organizm organizm : doDodania)
            organizmy.add(organizm);

        for (Organizm organizm : organizmy){
            organizm.zwiekszWiek();
            organizm.setWylaczonyzTury(false);
        }
    }

    public int getSzerokosc() {
        return szerokosc;
    }

    public int getWysokosc() {
        return wysokosc;
    }

    public int getTura() {
        return tura;
    }

    public Czlowiek getCzlowiek() {
        return czlowiek;
    }

    public Organizm getOrganizm(int x, int y) {
        return plansza[x][y];
    }

    public List<Organizm> getOrganizmy() {
        return organizmy;
    }

    @Override
    public void save(PrintWriter writer ) {
        writer.println(szerokosc);
        writer.println(wysokosc);
        writer.println(tura);
        writer.println(organizmy.size());
        for (Organizm e : organizmy){
            e.save(writer);
        }
    }

    @Override
    public void load(BufferedReader reader) throws IOException {
        szerokosc = Integer.parseInt(reader.readLine());
        wysokosc = Integer.parseInt(reader.readLine());
        tura = Integer.parseInt(reader.readLine());
        this.plansza = new Organizm[szerokosc][wysokosc];
        this.organizmy = new ArrayList<>();
        int size = Integer.parseInt(reader.readLine());

        for (int i = 0; i < size; i++) {
            String clazz = reader.readLine();
            Organizm nowyOrganizm = null;
            if( Wilk.class.getName().equals(clazz)) nowyOrganizm = new Wilk(0, 0, this);
            else if( Owca.class.getName().equals(clazz)) nowyOrganizm = new Owca(0, 0, this);
            else if( Lis.class.getName().equals(clazz)) nowyOrganizm = new Lis(0, 0, this);
            else if( Zolw.class.getName().equals(clazz)) nowyOrganizm = new Zolw(0, 0, this);
            else if( Antylopa.class.getName().equals(clazz)) nowyOrganizm = new Antylopa(0, 0, this);
            else if( Trawa.class.getName().equals(clazz)) nowyOrganizm = new Trawa(0, 0, this);
            else if( Mlecz.class.getName().equals(clazz)) nowyOrganizm = new Mlecz(0, 0, this);
            else if( Guarana.class.getName().equals(clazz)) nowyOrganizm = new Guarana(0, 0, this);
            else if( WilczeJagody.class.getName().equals(clazz)) nowyOrganizm = new WilczeJagody(0, 0, this);
            else if( BarszczSosnowskiego.class.getName().equals(clazz)) nowyOrganizm = new BarszczSosnowskiego(0, 0, this);
            else if( Czlowiek.class.getName().equals(clazz)) nowyOrganizm = new Czlowiek(0, 0, this);

            assert nowyOrganizm != null;
            nowyOrganizm.load(reader);
            dodajOrganizm(nowyOrganizm);
        }
    }

    public void zeruj() {
        szerokosc = 0;
        wysokosc = 0;
        czlowiek = null;
        plansza = null;
        tura = 0;
        organizmy = null;
    }
}
