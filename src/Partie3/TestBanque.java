package Partie3;
import Partie1.CompteBancaire;
import Partie2.Banque;
public class TestBanque {
    public static void main(String[] args) {
        Banque banque = new Banque("MaBanque");
        CompteBancaire c1 = new CompteBancaire("brahim", 1000, 500);
        CompteBancaire c2 = new CompteBancaire("mohammed", 2000, 300);
        CompteBancaire c3 = new CompteBancaire("ayoub", 1500, 200);
        banque.ajouterCompte(c1);
        banque.ajouterCompte(c2);
        banque.ajouterCompte(c3);
        c1.deposer(500);
        c2.retirer(2500);
        c1.virementVers(c3, 300);
        c1.calculerInterets();
        c2.calculerInterets();
        c3.calculerInterets();
        banque.afficherTous();
        System.out.println("Nombre total de comptes: " + CompteBancaire.getNbComptes());
    }
}