import java.util.List;

public class Main {

    public static void main(String[] args) {

        DataRetriever dataRetriever = new DataRetriever();


        // TEST requête c) Coût de réparation par marque et par mécanicien
        System.out.println("======== REQUÊTE C - Coût par marque et mécanicien ========");
        List<CoutReparationParMarque> listeCouts = dataRetriever.getCoutReparationParMarqueEtMecanicien();

        if (listeCouts.isEmpty()) {
            System.out.println("Aucun résultat trouvé.");
        } else {
            System.out.println("marque | nom_mecanicien | cout_reparation");
            for (CoutReparationParMarque item : listeCouts) {
                System.out.println(item.toString());
            }
        }

        System.out.println();


        // TEST requête d) Mécanicien avec le moins de revenus

        System.out.println("======== REQUÊTE D - Mécanicien le moins rentable ========");
        MecanicienCout mecanicien = dataRetriever.getMecanicienMoinsRentable();

        if (mecanicien == null) {
            System.out.println("Aucun résultat trouvé.");
        } else {
            System.out.println("mecanicien | cout_reparation_rapporte");
            System.out.println(mecanicien.toString());
        }
    }
}