
import java.util.List;

public class Main {

    public static void main(String[] args) {

        DataRetriever dataRetriever = new DataRetriever();

        // =============================================
        // TEST requête a)
        // Nombre de pièces vendues par marque
        // =============================================
        System.out.println("======== REQUÊTE A - Nombre de pièces par marque ========");
        List<VenteParMarque> listeParMarque = dataRetriever.getNbrePiecesParMarque();

        if (listeParMarque.isEmpty()) {
            System.out.println("Aucun résultat trouvé.");
        } else {
            System.out.println("marque | nbre_pieces");
            for (VenteParMarque item : listeParMarque) {
                System.out.println(item.toString());
            }
        }

        System.out.println();


        // TEST requête b) Nombre de pièces par modèle — 1 seule ligne

        System.out.println("======== REQUÊTE B - Nombre de pièces par modèle (1 ligne) ========");
        VenteParModele venteParModele = dataRetriever.getNbrePiecesParModele();

        if (venteParModele == null) {
            System.out.println("Aucun résultat trouvé.");
        } else {
            System.out.println("nbre_pieces_getz | nbre_pieces_pride | nbre_pieces_lacetti");
            System.out.println(venteParModele.toString());
        }

        System.out.println();


        // TEST requête c) Prix total des pièces vendues pour KIA

        System.out.println("======== REQUÊTE C - Prix total ventes KIA ========");
        double prixTotal = dataRetriever.getPrixTotalVentesKia();
        System.out.println("prix_total : " + prixTotal);
    }
}