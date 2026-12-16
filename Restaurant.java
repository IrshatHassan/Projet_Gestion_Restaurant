import java.util.ArrayList;

public class Restaurant {

    private String nomRestaurant;
    private String adresse;
    private ArrayList<Plat> menu;
    private ArrayList<Commande> commandes;

    public Restaurant(String nomRestaurant, String adresse) {
        this.nomRestaurant = nomRestaurant;
        this.adresse = adresse;
        this.menu = new ArrayList<>();
        this.commandes = new ArrayList<>();
    }

    public void ajouterPlatMenu(Plat plat) {
        menu.add(plat);
    }

    public void passerCommande(Commande commande) {
        commandes.add(commande);
    }

    @Override
    public String toString() {
        String resultat = "\nRestaurant : " + nomRestaurant + " Adresse : " + adresse + " ";

        resultat += "\nMenu :";
        for (int i = 0; i< menu.size(); i++) {
            Plat p = menu.get(i);
            resultat += p.getNom() + ": " + p.getPrix() + "€, ";
        }

        resultat += "\nCommandes :";
        for (int i = 0; i < commandes.size(); i++) {
            Commande c = commandes.get(i);
            resultat += c + " ";
        }
        return resultat;
    }
}