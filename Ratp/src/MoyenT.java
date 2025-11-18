import java.util.Scanner;

public abstract class MoyenT {
    protected String designation;
    protected String energie;
    protected int capacite;

    public MoyenT() {
        this.designation = "";
        this.energie = "";
        this.capacite = 0;
    }

    public void saisir() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Donner la designation :");
        this.designation = sc.next();
        System.out.println("Donner l'energie :");
        this.energie = sc.next();
        System.out.println("Donner la capacite :");
        this.capacite = sc.nextInt();
    }

    public void afficher() {
        System.out.println("La designation :"+ this.designation);
        System.out.println("La capacite :"+ this.capacite);
        System.out.println("L'energie utilisee :"+ this.energie);
    }

    public String getDesignation() {
        return designation;
    }

    public void setDesignation(String designation) {
        this.designation = designation;
    }

    public String getEnergie() {
        return energie;
    }

    public void setEnergie(String energie) {
        this.energie = energie;
    }

    public int getCapacite() {
        return capacite;
    }

    public void setCapacite(int capacite) {
        this.capacite = capacite;
    }


}