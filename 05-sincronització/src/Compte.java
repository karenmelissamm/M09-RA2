public class Compte {
    private static Compte compte;
    private float saldo;

    public float getSaldo() {
        return saldo;
    }

    public void setSaldo(float saldo) {
        this.saldo = saldo;
    }
    public static synchronized Compte getCompte(){
        if(compte==null){
            compte = new Compte();
        }
        return compte;
    }

}
