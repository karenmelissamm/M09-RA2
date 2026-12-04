import java.util.Random;

public class Soci extends Thread {
    private final Compte compte= Compte.getCompte();
    private final float aportacio=10f;
    private final int esperaMax=100;
    private Random random= new Random();
    private final int maxAnys=10;

    public Soci(){}

    public Compte getCompte() {
        return compte;
    }
    @Override 
    public void run(){
        for (int mes = 0; mes < maxAnys; mes++) {
            synchronized(compte){
                if(mes%2==0){
                    compte.setSaldo(compte.getSaldo()+aportacio);
                }else{
                    compte.setSaldo(compte.getSaldo()-aportacio);
                }
            }
            try {
                Thread.currentThread().join(1+random.nextInt(esperaMax));
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}
