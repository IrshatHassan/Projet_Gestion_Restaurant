public class Plat {

    private String nom;
    private double prix;
    private boolean disponible;

    public Plat(String nom, double prix, boolean disponible) {
        this.nom = nom;
        this.prix = prix;
        this.disponible = disponible;
    }

    public String getNom() {
        return nom;
    }
    public double getPrix() {
        return prix;
    }
    public boolean getDisponible() {
        return disponible;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }
    public void setPrix(double prix) {
        this.prix = prix;
    }
    public void changerDisponibilite(boolean disponible) {
        this.disponible = disponible;
    }

    @Override
    public String toString() {
        String dispo;
        if (disponible) {
            dispo = "Oui";
        } else {
            dispo = "Non";
        }
        return "Plat: " + nom + ", Prix: " + prix + "€, Disponible: " + dispo;
    }
}
