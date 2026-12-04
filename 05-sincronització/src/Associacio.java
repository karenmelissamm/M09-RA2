
public class Associacio {

    private final int numSocis=1000; 
    private final Soci[] socis;

    public Associacio(){
        socis=new Soci[numSocis];
        for (int i = 0; i < numSocis; i++) {
            socis[i]= new Soci();
        }
    }
    public void iniciaCompteTempsSoci(){
        for (Soci soci : socis) {
            soci.start();
        }
    }
    public void esperaPeriodeSocis(){
        for (Soci soci : socis) {
            try {
                soci.join();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
    public void mostraBalancCompte(){
        System.out.printf("Saldo: %.2f%n",Compte.getCompte().getSaldo());
    }
    public static void main(String[] args) {
        Associacio associacio= new Associacio();
        associacio.iniciaCompteTempsSoci();
        associacio.esperaPeriodeSocis();
        associacio.mostraBalancCompte();
    }



}