import java.util.Scanner;
import java.util.ArrayList;
public class Ratp {
    private ArrayList<MoyenT> lesMoyens;

    public Ratp() {
        this.lesMoyens = new ArrayList<MoyenT>();
    }

    public void ajouterMoyen() {
        Scanner sc = new Scanner(System.in);
        int choix;
        System.out.println("1-ajouter un bus");
        System.out.println("2-ajouter un metro");
        System.out.println(" Votre choix :");
        choix = sc.nextInt();
        switch(choix) {
            case 1 :{
                Bus unBus = new Bus();
                unBus.saisir();
                this.lesMoyens.add(unBus);
                System.out.println("Le bus a bien été ajouté !");
            }break;
            case 2 :{
                Metro unMetro = new Metro();
                unMetro.saisir();
                this.lesMoyens.add(unMetro);
                System.out.println("Le metro a bien été ajouté !");
            }break;
        }
    }

    public void listeMoyens() {
        System.out.println("Liste des moyens :");
        for (MoyenT unMoyen : this.lesMoyens) {
            unMoyen.afficher();
        }
    }

    public void listerMetro() {
        System.out.println("Liste des metros :");
        for (MoyenT unMoyen : this.lesMoyens) {
            if(unMoyen instanceof Metro) {
                ((Metro)unMoyen).afficher();
            }
        }
    }

    public void listerBus() {
        System.out.println("Liste des bus :");
        for (MoyenT unMoyen : this.lesMoyens) {
            if(unMoyen instanceof Bus) {
                ((Bus)unMoyen).afficher();
            }
        }
    }


    public int capaciteMoyenne() {
        int moy = 0;
        for (MoyenT unMoyen : this.lesMoyens) {
            moy += unMoyen.getCapacite();
        }
        return moy += (int)(this.lesMoyens.size());
    }

    public void listerBusMarque(String marque) {
        System.out.println("Bus de la marque "+marque);
        for (MoyenT unMoyen : this.lesMoyens) {
            if(unMoyen instanceof Bus) {
                if(((Bus)unMoyen).getMarque().equals(marque)){
                    ((Bus)unMoyen).afficher();
                }
            }
        }
    }

    public void listerMetrosRames(int nbRames) {
        System.out.println("Liste des metros avec le nb rames");
        for (MoyenT unMoyen : this.lesMoyens) {
            if(unMoyen instanceof Metro) {
                if(((Metro)unMoyen).getNbRames() == nbRames) {
                    ((Metro)unMoyen).afficher();
                }
            }
        }
    }

    public void menu() {
        int choix = 0;
        Scanner sc = new Scanner(System.in);
        do {
            System.out.println("____gestion RATP_____");
            System.out.println("1 - Ajouter un moyen");
            System.out.println("2 - Lister tous les moyens");
            System.out.println("3 - Lister les metros");
            System.out.println("4 - Lister les bus");
            System.out.println("5 - Capacite moyenne");
            System.out.println("6 - Lister Bus marque");
            System.out.println("7 - Lister metros nb rames");
            System.out.println("0 - quitter");
            System.out.println("Votre choix :");
            choix = sc.nextInt();

            switch(choix) {
                case 1 : this.ajouterMoyen();break;
                case 2 : this.listeMoyens();break;
                case 3 : this.listerMetro();break;
                case 4 : this.listerBus();break;
                case 5 : this.capaciteMoyenne();break;
                case 6 : {
                    System.out.println("Donner une marque :");
                    String marque = sc.next();
                    this.listerBusMarque(marque);
                }
                case 7 :{
                    System.out.println("Donner un nb rames :");
                    int nbRames = sc.nextInt();
                    this.listerMetrosRames(nbRames);
                }
            }
        }while(choix != 0);
    }
    public static void main (String args[]) {
        Ratp uneRATP = new Ratp();
        uneRATP.menu();
    }
}