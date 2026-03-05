import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class DataRetriever {


    // Méthode pour la requête a) Nombre de pièces vendues par marque

    public List<VenteParMarque> getNbrePiecesParMarque() {

        List<VenteParMarque> list = new ArrayList<>();

        try (Connection connection = DBConnection.getConnection()) {

            PreparedStatement preparedStatement = connection.prepareStatement(
                    "SELECT " +
                            "    mv.marque, " +
                            "    SUM(v.quantite) AS nbre_pieces " +
                            "FROM Modele_voiture mv " +
                            "JOIN Piece_auto pa ON pa.id_modele_voiture = mv.id " +
                            "JOIN Vente v ON v.id_piece_auto = pa.id " +
                            "GROUP BY mv.marque " +
                            "ORDER BY mv.marque"
            );

            ResultSet resultSet = preparedStatement.executeQuery();

            while (resultSet.next()) {
                VenteParMarque item = new VenteParMarque();
                item.setMarque(resultSet.getString("marque"));
                item.setNbrePieces(resultSet.getInt("nbre_pieces"));
                list.add(item);
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        return list;
    }


    // Méthode pour la requête b) Nombre de pièces par modèle — 1 seule ligne

    public VenteParModele getNbrePiecesParModele() {

        VenteParModele result = null;

        try (Connection connection = DBConnection.getConnection()) {

            PreparedStatement preparedStatement = connection.prepareStatement(
                    "SELECT " +
                            "    SUM(CASE WHEN mv.modele = 'GETZ'    THEN v.quantite ELSE 0 END) AS nbre_pieces_getz, " +
                            "    SUM(CASE WHEN mv.modele = 'PRIDE'   THEN v.quantite ELSE 0 END) AS nbre_pieces_pride, " +
                            "    SUM(CASE WHEN mv.modele = 'LACETTI' THEN v.quantite ELSE 0 END) AS nbre_pieces_lacetti " +
                            "FROM Vente v " +
                            "JOIN Piece_auto pa ON v.id_piece_auto = pa.id " +
                            "JOIN Modele_voiture mv ON pa.id_modele_voiture = mv.id"
            );

            ResultSet resultSet = preparedStatement.executeQuery();

            if (resultSet.next()) {
                result = new VenteParModele();
                result.setNbrePiecesGetz(resultSet.getInt("nbre_pieces_getz"));
                result.setNbrePiecesPride(resultSet.getInt("nbre_pieces_pride"));
                result.setNbrePiecesLacetti(resultSet.getInt("nbre_pieces_lacetti"));
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        return result;
    }


    // Méthode pour la requête c) Prix total des pièces vendues pour KIA

    public double getPrixTotalVentesKia() {

        double prixTotal = 0;

        try (Connection connection = DBConnection.getConnection()) {

            PreparedStatement preparedStatement = connection.prepareStatement(
                    "SELECT " +
                            "    SUM(pa.prix * v.quantite) AS prix_total " +
                            "FROM Vente v " +
                            "JOIN Piece_auto pa ON v.id_piece_auto = pa.id " +
                            "JOIN Modele_voiture mv ON pa.id_modele_voiture = mv.id " +
                            "WHERE mv.marque = 'KIA'"
            );

            ResultSet resultSet = preparedStatement.executeQuery();

            if (resultSet.next()) {

                prixTotal = resultSet.getDouble("prix_total");
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        return prixTotal;
    }
}
