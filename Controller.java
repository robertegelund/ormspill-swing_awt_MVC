import java.lang.reflect.InvocationTargetException;
import javax.swing.SwingUtilities;

public class Controller {
    private View view;
    private Model model;
    private Thread slangeTraad = null;

    Controller(int antRader, int antKolonner, int antSkatter) {
        view = new View(this, antRader, antKolonner);
        model = new Model(view, antRader, antKolonner, antSkatter);

        class Slange implements Runnable {
            @Override
            public void run() {
                try {
                    while(!hentErSpillSlutt()) {
                        Thread.sleep(2000);
                        // Modell og Swing-komponenter oppdateres kun paa EDT
                        SwingUtilities.invokeAndWait(() -> flyttSlange(hentSlangeRetning()));
                    }
                    SwingUtilities.invokeLater(view::gameOver);
                } catch (InterruptedException e) {
                    System.out.println("Slangetraaden ble avbrutt.");
                } catch (InvocationTargetException e) {
                    throw new RuntimeException(e.getCause());
                }
            }
        }
        slangeTraad = new Thread(new Slange());
        slangeTraad.start();
    }
    
    public void flyttSlange(String retning) {
       model.flyttSlange(retning);
    }

    public void endreRetning(String retning) {
       model.endreRetning(retning);
    }

    public String hentSlangeRetning() {
        return model.hentSlangeRetning();
    }

    public boolean hentErSpillSlutt() {
        return model.hentErSpillSlutt();
    }

    public void endreSpilletErSlutt() {
        model.endreSpilletErSlutt();
    }
}