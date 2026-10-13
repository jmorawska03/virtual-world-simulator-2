package projekt;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.PrintWriter;
import java.awt.*;

public abstract class Organizm implements Save {
    protected int sila;
    protected int x, y;
    protected int wiek;
    protected boolean wylaczonyZTury;
    protected final int inicjatywa;
    protected final Swiat swiat;
    protected final char symbol;
    protected final Color color;

    public Organizm(int sila, int inicjatywa, int x, int y, Swiat swiat, char symbol, Color color) {
        this.sila = sila;
        this.inicjatywa = inicjatywa;
        this.x = x;
        this.y = y;
        this.swiat = swiat;
        this.wiek = 0;
        this.wylaczonyZTury = false;
        this.symbol = symbol;
        this.color = color;
    }

    public Swiat getSwiat() {
        return swiat;
    }

    public int getInicjatywa() {
        return inicjatywa;
    }

    public int getWiek() {
        return wiek;
    }

    public int getSila() {
        return sila;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public char getSymbol() {
        return symbol;
    }

    public Color getKolor() {
        return color;
    }

    public boolean getWylaczonyzTury() {
        return wylaczonyZTury;
    }

    public void setSila(int sila) {
        this.sila = sila;
    }

    public void setX(int x) {
        this.x = x;
    }

    public void setY(int y) {
        this.y = y;
    }

    public void setWylaczonyzTury(boolean wylaczonyZTury) {
        this.wylaczonyZTury = wylaczonyZTury;
    }

    public void zwiekszWiek() {
        wiek++;
    }
    public void zwiekszSile(int ile) {
        setSila(getSila() + ile);
    }

    @Override
    public void save(PrintWriter writer) {
        writer.println(this.getClass().getName());
        writer.println(getX());
        writer.println(getY());
    }

    @Override
    public void load(BufferedReader reader) throws IOException {
        x = Integer.parseInt(reader.readLine());
        y = Integer.parseInt(reader.readLine());
    }

    public abstract void akcja();
    public abstract boolean kolizja(Organizm inny);
    public abstract void rysowanie();
}
