public class Associacio {
    private final int numSocis = 1000;
    private final Soci[] socis;

    public Associacio() {
        this.socis = new Soci[numSocis];
        for (int i = 0; i < numSocis; i++) {
            socis[i] = new Soci();
        }
    }

    public void iniciaCompteTempsSocis() {
        for (int i = 0; i < numSocis; i++) {
            socis[i].start();
        }
    }

    public void esperaPeriodeSocis() {
        for (int i = 0; i < numSocis; i++) {
            try {
                socis[i].join();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }

    public void mostraBalancComptes() {
        float saldoFinal = Compte.getInstancia().getSaldo();
        System.out.printf("Saldo: %.2f%n", saldoFinal);
    }

    public static void main(String[] args) {
        Associacio associacio = new Associacio();
        associacio.iniciaCompteTempsSocis();
        associacio.esperaPeriodeSocis();
        associacio.mostraBalancComptes();
    }
}
