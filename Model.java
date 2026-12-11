import java.util.ArrayList;
import java.util.List;

public class Model {
    private int antRader, antKolonner, antSkatter;
    private String[][] skatter;
    private List<int[]> slange;
    private View view;
    private String forrigeRetning = "OST";
    private String slangeRetning = "OST";
    private volatile boolean spillErSlutt = false;

    Model(View view, int antRader, int antKolonner, int antSkatter) {
        this.view = view;
        this.antRader = antRader; this.antKolonner = antKolonner; 
        this.antSkatter = antSkatter;
        skatter = new String[antRader][antKolonner];
        slange = new ArrayList<>();
        
        leggTilSlangehode();
        for(int i = 0; i < antSkatter; i++) leggTilSkatt(); 
    }

    public List<int[]> hentSlange() { return slange; }
    public String hentSlangeRetning() { return slangeRetning; }
    public int hentSlangeLengde() { return slange.size(); }
    public boolean hentErSpillSlutt() { return spillErSlutt; }
    public void endreSpilletErSlutt() { spillErSlutt = true;}

    public void flyttSlange(String retning) {
        forrigeRetning = retning;
        
        int rad = slange.get(slange.size() - 1)[0]; 
        int kolonne = slange.get(slange.size() - 1)[1];
        
        if(retning.equals("NORD")) rad--;
        else if(retning.equals("SOR")) rad++;
        else if(retning.equals("VEST")) kolonne--;
        else if(retning.equals("OST")) kolonne++;

        if(rad < 0 || rad >= antRader || kolonne < 0 || kolonne >= antKolonner) {
            // Slangen er ikke skjult ennaa, saa den blir staaende synlig
            spillErSlutt = true;
            return;
        }
        
        skjulSlangedeler();
        if(skatter[rad][kolonne] == null) { 
            slange.remove(0);
            slange.add(new int[] {rad, kolonne} );
        } else {
            fjernSkatt(rad, kolonne);
            leggTilSlangedel(rad, kolonne);
            leggTilSkatt();
        }

        visSlangedeler();
        if(!trefferSlangenSegSelv()) { 
            view.visSlangeLengde(slange.size());
        } else {
            spillErSlutt = true;
        }
    }

    public void endreRetning(String retning) {
        if(retning.equals("VEST") && !forrigeRetning.equals("OST")) slangeRetning = "VEST";
        else if(retning.equals("NORD") && !forrigeRetning.equals("SOR")) slangeRetning = "NORD";
        else if(retning.equals("OST") && !forrigeRetning.equals("VEST")) slangeRetning = "OST";
        else if(retning.equals("SOR") && !forrigeRetning.equals("NORD")) slangeRetning = "SOR";
    }

    public void leggTilSkatt() {
        // Trekker blant ledige ruter, saa et fullt brett ikke gir evig loekke
        List<int[]> ledige = new ArrayList<>();
        for(int rad = 0; rad < antRader; rad++) {
            for(int kolonne = 0; kolonne < antKolonner; kolonne++) {
                if(skatter[rad][kolonne] == null && !erSlangedel(rad, kolonne)) {
                    ledige.add(new int[] {rad, kolonne});
                }
            }
        }
        if(ledige.isEmpty()) return;

        int[] rute = ledige.get((int)(Math.random() * ledige.size()));
        skatter[rute[0]][rute[1]] = "$";
        view.tegnSkatt(rute[0], rute[1]);
    }

    private boolean erSlangedel(int rad, int kolonne) {
        for(int[] posisjon : slange) {
            if(posisjon[0] == rad && posisjon[1] == kolonne) return true;
        }
        return false;
    }

    private void leggTilSlangehode() {
        int rad = (antRader / 2) - 1;
        int kolonne = (antKolonner / 2) - 1;
        int[] posisjon = new int[] {rad, kolonne};
        view.tegnSlangedel("O", rad, kolonne);
        slange.add(posisjon);
        view.visSlangeLengde(hentSlangeLengde());
    }

    public void leggTilSlangedel(int rad, int kolonne) {
        slange.add(new int[] {rad, kolonne});
    }

    private void visSlangedeler() {
        for(int i = 0; i < slange.size(); i++) {
            int[] posisjon = slange.get(i);
            String del = (i == slange.size() - 1) ? "O" : "+";
            view.tegnSlangedel(del, posisjon[0], posisjon[1]);
        }
    }

    private void skjulSlangedeler() {
        for(int[] posisjon : slange) {
            view.fjernSlangedel(posisjon[0], posisjon[1]);
        }
    } 

    public void fjernSkatt(int rad, int kolonne) {
        skatter[rad][kolonne] = null;
    }

    private boolean trefferSlangenSegSelv() {
        // Bare hodet kan ha flyttet inn i en annen slangedel
        int[] hode = slange.get(slange.size() - 1);
        for(int i = 0; i < slange.size() - 1; i++) {
            if(slange.get(i)[0] == hode[0] && slange.get(i)[1] == hode[1]) return true;
        }
        return false;
    }
}