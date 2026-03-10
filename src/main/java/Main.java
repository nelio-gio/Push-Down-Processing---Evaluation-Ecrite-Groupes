import java.util.List;

public class Main {

    public static void main(String[] args) {

        DataRetriever dataRetriever = new DataRetriever();


        // TEST requête a) Nombre de pièces vendues par marque et modèle

        System.out.println("======== REQUÊTE A - Nombre de pièces par marque et modèle ========");
        List<VenteParMarqueModele> listeParMarqueModele = dataRetriever.getNbrePiecesParMarqueEtModele();

        if (listeParMarqueModele.isEmpty()) {
            System.out.println("Aucun résultat trouvé.");
        } else {
            System.out.println("marque | modele | nbre_pieces_vendus");
            for (VenteParMarqueModele item : listeParMarqueModele) {
                System.out.println(item.toString());
            }
        }

        System.out.println();


        // TEST requête b) Nombre total par marque — 1 seule ligne

        System.out.println("======== REQUÊTE B - Nombre de pièces par marque (1 ligne) ========");
        VentePivot ventePivot = dataRetriever.getNbrePiecesParMarquePivot();

        if (ventePivot == null) {
            System.out.println("Aucun résultat trouvé.");
        } else {
            System.out.println("nbre_piece_kia | nbre_piece_daewoo");
            System.out.println(ventePivot.toString());
        }

        System.out.println();


        // TEST requête c) Pourcentage de ventes par marque avant le 01/01/2026

        System.out.println("======== REQUÊTE C - Pourcentage de ventes avant 2026 ========");
        List<PourcentageVente> listePourcentage = dataRetriever.getPourcentageVentesAvant2026();

        if (listePourcentage.isEmpty()) {
            System.out.println("Aucun résultat trouvé.");
        } else {
            System.out.println("marque | pourcentage");
            for (PourcentageVente item : listePourcentage) {
                System.out.println(item.toString());
            }
        }
    }
}