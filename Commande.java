import java.util.ArrayList;

public class Commande {

    private int numCommande;
    private ArrayList<Plat> plats;
    private double prixTotal;

    public Commande(int numCommande) {
        this.numCommande = numCommande;
        this.plats = new ArrayList<>();
        this.prixTotal = 0;
    }

    public void ajouterPlat(Plat plat) {
        if (plat.getDisponible()) {
            plats.add(plat);
            prixTotal += plat.getPrix();
        } else {
            System.out.println("Plat non disponible : " + plat.getNom());
        }
    }

    @Override
    public String toString() {
        String resultat = "Commande n°" + numCommande + "\nPlats:";

        for (int i = 0; i < plats.size(); i++) {
            Plat p = plats.get(i);
            resultat += "\nPlat: " + p.getNom() + ", Prix: " + p.getPrix() + "€";
        }
        resultat += "\nPrix total: " + prixTotal + "€";
        return resultat;
    }
}