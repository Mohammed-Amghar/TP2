package Partie2;
import Partie1.CompteBancaire;
import java.util.ArrayList;
public class Banque {
    private String nom;
    private ArrayList<CompteBancaire> comptes;
    public Banque(String nom) {
        this.nom = nom;
        comptes = new ArrayList<>();
    }
    public void ajouterCompte(CompteBancaire c) {
        comptes.add(c);
    }
    public void afficherTous() {
        for (CompteBancaire c : comptes) {
            c.afficher();
        }
    }
}