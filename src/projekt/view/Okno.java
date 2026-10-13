package projekt.view;
import projekt.Swiat;
import projekt.animals.*;
import projekt.plants.*;

import javax.swing.*;
import java.awt.*;
import java.io.*;
import java.util.LinkedList;
import java.util.List;

public class Okno extends JFrame {
    private Swiat swiat;
    private Plansza plansza;
    private final int SIZE = 20;
    private final int OKNO_SIZE_SZEROKOSC = 1200;
    private final int OKNO_SIZE_WYSOKOSC = 700;
    private final int LICZBA_LOGOW = 30;
    private JLabel tury, infoCzlowiek;
    private JTextArea textArea;
    private List<String> logList;

    public Okno(){
        super("Symulator Wirtualnego Świata");
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setSize( OKNO_SIZE_SZEROKOSC, OKNO_SIZE_WYSOKOSC);
        this.setLayout(new BorderLayout());

        initSwiat();
        initOrganizmy();
        initInfo();
        initPlansza();
        initLog();
        this.setResizable(true);
        add(initMenuBar(), BorderLayout.SOUTH);

        logList = new LinkedList<>();
        Logi cos = new Logi(this);
        System.setOut(new PrintStream(cos));
        setVisible(true);
    }

    private void initInfo() {
        JPanel infoPanel = new JPanel();
        JLabel autorLabel = new JLabel("Autor: Julia Morawska, Nr Indeksu: 198209");
        tury = new JLabel("Tura: "+ swiat.getTura());
        infoCzlowiek = new JLabel(getUltStatus());

        infoPanel.add(autorLabel);
        infoPanel.add(tury);
        infoPanel.add(infoCzlowiek);

        add(infoPanel, BorderLayout.NORTH);
    }

    private String getUltStatus() {
        if(swiat.getCzlowiek() == null) return "";
        if(swiat.getCzlowiek().isUmiejetnoscAktywna())
            return "ult aktywny: " + swiat.getCzlowiek().getTuryUmiejetnosci();
        return "ult cooldown: " + swiat.getCzlowiek().getCooldown();
    }

    private JPanel initMenuBar() {
        JButton nowaTuraButton = new JButton("Nowa Tura");
        nowaTuraButton.addActionListener(e -> {
            swiat.wykonajTure();
            tury.setText("Tura: " + swiat.getTura());
            infoCzlowiek.setText(getUltStatus());
            plansza.repaint();
        });

        JButton zapiszButton = new JButton("Zapisz stan");
        zapiszButton.addActionListener(e -> {
            try (PrintWriter writer = new PrintWriter(new FileWriter("stan_gry.txt"))) {
                    swiat.save(writer);
            }
            catch (IOException ex) {
                ex.printStackTrace();
            }
        });

        JButton wczytajButton = new JButton("Wczytaj stan");
        wczytajButton.addActionListener(e -> {
            try (BufferedReader reader = new BufferedReader(new FileReader("stan_gry.txt"))) {
                swiat.zeruj();
                swiat.load(reader);
                plansza.repaint();
            }
            catch (IOException ex) {
                ex.printStackTrace();
            }
        });

        JButton calopalenieButton = new JButton("Całopalenie");
        calopalenieButton.addActionListener(e -> {
            if(swiat.getCzlowiek() != null)
                swiat.getCzlowiek().aktywujUmiejetnosc();
            infoCzlowiek.setText(getUltStatus());
            plansza.repaint();
        });

        JPanel panel = new JPanel();
        panel.add(nowaTuraButton);
        panel.add(zapiszButton);
        panel.add(wczytajButton);
        panel.add(calopalenieButton);
        return panel;
    }

    private void initPlansza() {
        plansza = new Plansza(swiat);
        add(plansza, BorderLayout.CENTER);
    }

    private void initLog() {
        textArea = new JTextArea();
        textArea.setEditable(false);
        textArea.setLineWrap(true);
        textArea.setWrapStyleWord(true);
        textArea.setPreferredSize(new Dimension(420, swiat.getSzerokosc()));
        JPanel logPanel = new JPanel(new BorderLayout());
        logPanel.add(textArea, BorderLayout.CENTER);
        add(logPanel, BorderLayout.EAST);
    }

    public void addLog(String log) {
        if (logList.size() >= LICZBA_LOGOW)
            logList.remove(0);

        logList.add(log.trim());
        updateTextArea();
    }

    private void updateTextArea() {
        StringBuilder sb = new StringBuilder();
        for (String log : logList)
            sb.append(log).append("\n");

        textArea.setText(sb.toString());
    }

    private void initOrganizmy() {
        swiat.dodajOrganizm(new Czlowiek(10, 10, swiat));
        swiat.dodajOrganizm(new Wilk(7, 15, swiat));
        swiat.dodajOrganizm(new Owca(6, 6, swiat));
        swiat.dodajOrganizm(new Owca(16, 7, swiat));
        swiat.dodajOrganizm(new Lis(7, 7, swiat));
        swiat.dodajOrganizm(new Lis(13, 7, swiat));
        swiat.dodajOrganizm(new Zolw(8, 8, swiat));
        swiat.dodajOrganizm(new Antylopa(2, 19, swiat));
        swiat.dodajOrganizm(new Trawa(12, 12, swiat));
        swiat.dodajOrganizm(new Mlecz(13, 13, swiat));
        swiat.dodajOrganizm(new Guarana(14, 14, swiat));
        swiat.dodajOrganizm(new Guarana(3, 4, swiat));
        swiat.dodajOrganizm(new WilczeJagody(1, 1, swiat));
        swiat.dodajOrganizm(new BarszczSosnowskiego(16, 16, swiat));
    }

    private void initSwiat(){
        swiat = new Swiat(SIZE, SIZE);
    }
}
