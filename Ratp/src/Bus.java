import java.util.Scanner;
public class Bus extends MoyenT {

    private String marque, type;

    public Bus() {
        super();
        this.marque = "";
        this.type = "";
    }

    public void saisir() {
        Scanner sc = new Scanner(System.in);
        super.saisir();
        System.out.println("Donner la marque du bus :");
        this.marque = sc.next();
        System.out.println("Donner le type de bus :");
        this.type = sc.next();

    }

    public void afficher() {
        super.afficher();
        System.out.println("La marque du bus :" +this.marque);
        System.out.println("Le type de bus :" +this.type);
    }

    public String getMarque() {
        return marque;
    }

    public void setMarque(String marque) {
        this.marque = marque;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }


}