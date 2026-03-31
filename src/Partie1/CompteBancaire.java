package Partie1;
public class CompteBancaire {

    private int numero;
    private String titulaire;
    private double solde;
    private double decouvertAutorise;

    private static int nbComptes = 0;
    private static double tauxInteret = 0.03;
    public CompteBancaire() {
        this.numero =nbComptes++;
        this.titulaire = "Inconnu";
        this.solde = 0;
        this.decouvertAutorise = 0;
    }
    public CompteBancaire(String titulaire, double solde, double decouvertAutorise) {
        this.numero =nbComptes++;
        this.titulaire = titulaire;
        this.solde = solde;
        this.decouvertAutorise = decouvertAutorise;
    }

    public double getSolde() {
        return solde;
    }

    public String getTitulaire() {
        return titulaire;
    }

    public void afficher() {
        System.out.println("Numéro est:  " + numero);
        System.out.println("Titulaire: " + titulaire);
        System.out.println("Solde est :" + solde);
        System.out.println("Découvert autorisé: " + decouvertAutorise);
    }

    public void deposer(double montant) {
        if (montant > 0) {
            solde = solde+ montant;
        } else {
            System.out.println("Montant de dépôt invalide");
        }
    }

    public void retirer(double montant) {
        if (montant > 0 && solde - montant >= -decouvertAutorise) {
            solde -= montant;
            System.out.println("Retrait autorisé");
        } else {
            System.out.println("Retrait refusé");
        }
    }

    public void virementVers(CompteBancaire autre, double montant) {
        if (montant > 0 && solde - montant >= -decouvertAutorise) {
            this.solde = solde-montant;
            autre.solde = solde + montant;
        }
        else {
            System.out.println("Virement impossible : solde insuffisant");
        }
    }

    public void calculerInterets() {
        solde += solde * tauxInteret;
    }

    public static int getNbComptes() {
        return nbComptes;
    }
 }