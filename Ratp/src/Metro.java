import java.util.Scanner;
public class Metro extends MoyenT {

    private int nbRames;
    private String constructeur;

    public Metro() {
        super();
        this.nbRames = 0;
        this.constructeur = "";
    }

    public void saisir() {
        super.saisir();
        Scanner sc = new Scanner(System.in);
        System.out.println("Donner le nombre de Rames :");
        this.nbRames = sc.nextInt();
        System.out.println("Donner le constructeur :");
        this.constructeur = sc.next();

    }

    public void afficher() {

        super.afficher();
        System.out.println("Le nombre de rames :"+ this.nbRames);
        System.out.println("Le constructeur :"+ this.constructeur);
    }

    public int getNbRames() {
        return nbRames;
    }

    public void setNbRames(int nbRames) {
        this.nbRames = nbRames;
    }

    public String getConstructeur() {
        return constructeur;
    }

    public void setConstructeur(String constructeur) {
        this.constructeur = constructeur;
    }
}