import java.util.Random;

public class Filosof extends Thread {
    private String nom;
    private Forquilla forquillaDreta;
    private Forquilla forquillaEsquerra;
    private int gana;
    private Random random;

    public Filosof(String nom) {
        this.nom = nom;
        this.gana = 0;
        this.random = new Random();
    }

    public void setForquillaDreta(Forquilla forquillaDreta) {
        this.forquillaDreta = forquillaDreta;
    }

    public void setForquillaEsquerra(Forquilla forquillaEsquerra) {
        this.forquillaEsquerra = forquillaEsquerra;
    }

    public Forquilla getForquillaDreta() {
        return forquillaDreta;
    }

    public Forquilla getForquillaEsquerra() {
        return forquillaEsquerra;
    }

    public String getNom() {
        return nom;
    }

    public void pensar() {
        System.out.println("Filòsof: " + nom + " pensant");
        try {
            Thread.sleep(1000 + random.nextInt(1001));
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    public void menjar() {
        boolean haMenjat = false;

        while (!haMenjat) {
            if (!forquillaEsquerra.isEnUs()) {
                forquillaEsquerra.setEnUs(true);
                System.out.println("Filòsof: " + nom + " agafa la forquilla esquerra " + forquillaEsquerra.getNumero());

                if (!forquillaDreta.isEnUs()) {
                    forquillaDreta.setEnUs(true);
                    System.out.println("Filòsof: " + nom + " agafa la forquilla dreta " + forquillaDreta.getNumero());

                    System.out.println("Filòsof: " + nom + " menja");
                    try {
                        Thread.sleep(1000 + random.nextInt(1001));
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }

                    // Allibera les dues forquilles en acabar
                    forquillaDreta.setEnUs(false);
                    forquillaEsquerra.setEnUs(false);
                    System.out.println("Filòsof: " + nom + " ha acabat de menjar");
                    haMenjat = true;

                } else {
                    forquillaEsquerra.setEnUs(false);
                    System.out.println("Filòsof: " + nom + " deixa l'esquerra(" + forquillaEsquerra.getNumero() + ") i espera (dreta ocupada)");
                    gana++;
                    System.out.println("Filòsof: " + nom + " gana=" + gana);
                    esperaSenseCoberts();
                }
            } else {
                gana++;
                System.out.println("Filòsof: " + nom + " gana=" + gana);
                esperaSenseCoberts();
            }
        }
    }

    private void esperaSenseCoberts() {
        try {
            Thread.sleep(500 + random.nextInt(501));
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void run() {
        while (true) {
            pensar();
            menjar();
        }
    }
}
