package session10;

public class ContBancar {

    private String titular;
    private int sold;

    private static double dobanda = 0.08;

    public ContBancar(String titular, int sold) {
        this.titular = titular;
        this.sold = sold;
    }

    public void depunere(int suma) {
        if (suma >= 0)
            sold = sold + suma;
        else System.out.println("suma negativa");
    }

    public void retragere(int suma) {
        if (suma >= 0)
            sold = sold - suma;
        else System.out.println("suma este pozitiva, trebuie sa fie negativa");
    }

    public static void setDobanda(double valoare){
        dobanda = valoare;
    }

    public void getDetails(){
        System.out.println("titular: "+ titular);
        System.out.println("sold: " + sold);
        System.out.println("dobanda: " + dobanda);
    }

}

