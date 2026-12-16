public class GestionRestaurant {
    public static void copier(Plat p1, Plat p2) {
        p1.setNom(p2.getNom());
        p1.setPrix(p2.getPrix());
        p1.changerDisponibilite(p2.getDisponible());
    }

    public static void main(String[] args) {
        Plat plat1 = new Plat("Pizza", 10, true);
        System.out.println(plat1);
        plat1.changerDisponibilite(false);
        System.out.println(plat1);

        Plat plat2 = new Plat("Pizza", 10, true);
        System.out.println("plat1 == plat2 : " + (plat1 == plat2));
        plat2 = plat1;
        plat1.changerDisponibilite(true);
        System.out.println("plat1 : ' " + plat1 + " '");
        System.out.println("plat2 : ' " + plat2 + " '");

        Plat plat3 = new Plat("Burger", 8, true);
        copier(plat3, plat1);
        System.out.println("plat3 après copie : ' " + plat3 + " '");

        Restaurant resto = new Restaurant("Mcdo", "Lyon");

        Plat p1 = new Plat("Pizza", 10, true);
        Plat p2 = new Plat("Pâte", 12, true);
        Plat p3 = new Plat("Burger", 8, false);
        Plat p4 = new Plat("Tacos", 7, true);

        resto.ajouterPlatMenu(p1);
        resto.ajouterPlatMenu(p2);
        resto.ajouterPlatMenu(p3);
        resto.ajouterPlatMenu(p4);

        Commande c1 = new Commande(1);
        c1.ajouterPlat(p1);
        c1.ajouterPlat(p2);
        c1.ajouterPlat(p3);
        c1.ajouterPlat(p4);

        resto.passerCommande(c1);
        System.out.print(resto);
    }
}
