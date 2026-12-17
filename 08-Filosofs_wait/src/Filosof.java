import java.util.Random;

public class Filosof extends Thread {
    private int numComensal;
    private Forquilla forquillaEsquerra;
    private Forquilla forquillaDreta;
    private int gana;
    private Random random;

    public Filosof(int numComensal) {
        super("Fil" + numComensal);
        this.numComensal = numComensal;
        this.gana = 0;
        this.random = new Random();
    }

    public int getNumComensal() {
        return numComensal;
    }

    public Forquilla getForquillaEsquerra() {
        return forquillaEsquerra;
    }

    public void setForquillaEsquerra(Forquilla forquillaEsquerra) {
        this.forquillaEsquerra = forquillaEsquerra;
    }

    public Forquilla getForquillaDreta() {
        return forquillaDreta;
    }

    public void setForquillaDreta(Forquilla forquillaDreta) {
        this.forquillaDreta = forquillaDreta;
    }

    public void pensar() {
        System.out.println(getName() + " pensant");
        try {
            // Pensa entre 1s (1000ms) i 2s (2000ms)
            Thread.sleep(1000 + random.nextInt(1001));
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    public void agafarForquillaEsquerra() {
        synchronized (forquillaEsquerra) {
            while (forquillaEsquerra.getPropietari() != Forquilla.LLIURE) {
                System.out.println(getName() + " espera forquilla esq en mans de:" + forquillaEsquerra.getPropietari());
                try {
                    forquillaEsquerra.wait();
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
            forquillaEsquerra.setPropietari(numComensal);
        }
    }

    public boolean agafarForquillaDreta() {
        synchronized (forquillaDreta) {
            if (forquillaDreta.getPropietari() == Forquilla.LLIURE) {
                forquillaDreta.setPropietari(numComensal);
                return true;
            }
            return false;
        }
    }

    public void agafarForquilles() {
        boolean teLesDues = false;
        while (!teLesDues) {
            System.out.println(getName() + " intenta agafar forquilla esquerra");
            agafarForquillaEsquerra();

            if (agafarForquillaDreta()) {
                teLesDues = true;
                System.out.println(getName() + " té forquilles esq(" + forquillaEsquerra.getNumero()
                        + ") dreta(" + forquillaDreta.getNumero() + ") i gana:" + gana);
            } else {
                // La dreta està ocupada: deixem l'esquerra, notifiquem i esperem 0,5s - 1s
                synchronized (forquillaEsquerra) {
                    forquillaEsquerra.setPropietari(Forquilla.LLIURE);
                    forquillaEsquerra.notifyAll();
                }
                gana++;
                esperaSenseCoberts();
            }
        }
    }

    public void dixarForquilles() {
        synchronized (forquillaEsquerra) {
            forquillaEsquerra.setPropietari(Forquilla.LLIURE);
            forquillaEsquerra.notifyAll();
        }
        synchronized (forquillaDreta) {
            forquillaDreta.setPropietari(Forquilla.LLIURE);
            forquillaDreta.notifyAll();
        }
    }

    private void esperaSenseCoberts() {
        try {
            // Espera entre 0,5s (500ms) i 1s (1000ms)
            Thread.sleep(500 + random.nextInt(501));
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    public void menjar() {
        agafarForquilles();
        System.out.println(getName() + " menja");
        try {
            // Menja entre 1s (1000ms) i 2s (2000ms)
            Thread.sleep(1000 + random.nextInt(1001));
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        System.out.println(getName() + " ha acabat de menjar");
        dixarForquilles();
    }

    @Override
    public void run() {
        while (true) {
            menjar();
            pensar();
        }
    }
}