import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class DataRetriever {


    // Méthode pour la requête a) Nombre de pièces vendues par marque et modèle

    public List<VenteParMarqueModele> getNbrePiecesParMarqueEtModele() {

        List<VenteParMarqueModele> list = new ArrayList<>();

        try (Connection connection = DBConnection.getConnection()) {

            PreparedStatement preparedStatement = connection.prepareStatement(
                    "SELECT " +
                            "    mv.marque, " +
                            "    mv.modele, " +
                            "    COALESCE(SUM(v.quantite), 0) AS nbre_pieces_vendus " +
                            "FROM Modele_voiture mv " +
                            "LEFT JOIN Piece_auto pa ON pa.id_modele_voiture = mv.id " +
                            "LEFT JOIN Vente v ON v.id_piece_auto = pa.id " +
                            "GROUP BY mv.marque, mv.modele " +
                            "ORDER BY mv.marque, mv.modele"
            );

            ResultSet resultSet = preparedStatement.executeQuery();

            while (resultSet.next()) {
                VenteParMarqueModele item = new VenteParMarqueModele();
                item.setMarque(resultSet.getString("marque"));
                item.setModele(resultSet.getString("modele"));
                item.setNbrePiecesVendus(resultSet.getInt("nbre_pieces_vendus"));
                list.add(item);
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        return list;
    }


    // Méthode pour la requête b) Nombre total de pièces par marque — 1 seule ligne

    public VentePivot getNbrePiecesParMarquePivot() {

        VentePivot result = null;

        try (Connection connection = DBConnection.getConnection()) {

            PreparedStatement preparedStatement = connection.prepareStatement(
                    "SELECT " +
                            "    COALESCE(SUM(CASE WHEN mv.marque = 'KIA'    THEN v.quantite ELSE 0 END), 0) AS nbre_piece_kia, " +
                            "    COALESCE(SUM(CASE WHEN mv.marque = 'DAEWOO' THEN v.quantite ELSE 0 END), 0) AS nbre_piece_daewoo " +
                            "FROM Vente v " +
                            "JOIN Piece_auto pa ON v.id_piece_auto = pa.id " +
                            "JOIN Modele_voiture mv ON pa.id_modele_voiture = mv.id"
            );

            ResultSet resultSet = preparedStatement.executeQuery();

            if (resultSet.next()) {
                result = new VentePivot();
                result.setNbrePieceKia(resultSet.getInt("nbre_piece_kia"));
                result.setNbrePieceDaewoo(resultSet.getInt("nbre_piece_daewoo"));
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        return result;
    }


    // Méthode pour la requête c) Pourcentage de ventes par marque avant le 01/01/2026
    public List<PourcentageVente> getPourcentageVentesAvant2026() {

        List<PourcentageVente> list = new ArrayList<>();

        try (Connection connection = DBConnection.getConnection()) {

            PreparedStatement preparedStatement = connection.prepareStatement(
                    "SELECT " +
                            "    mv.marque, " +
                            "    ROUND( " +
                            "        100.0 * SUM(v.quantite) / NULLIF( " +
                            "            (SELECT SUM(v2.quantite) FROM Vente v2 WHERE v2.\"date\" < '2026-01-01'), " +
                            "            0 " +
                            "        ), " +
                            "        2 " +
                            "    ) AS pourcentage " +
                            "FROM Vente v " +
                            "JOIN Piece_auto pa ON v.id_piece_auto = pa.id " +
                            "JOIN Modele_voiture mv ON pa.id_modele_voiture = mv.id " +
                            "WHERE v.\"date\" < '2026-01-01' " +
                            "GROUP BY mv.marque " +
                            "ORDER BY mv.marque"
            );

            ResultSet resultSet = preparedStatement.executeQuery();

            while (resultSet.next()) {
                PourcentageVente item = new PourcentageVente();
                item.setMarque(resultSet.getString("marque"));
                item.setPourcentage(resultSet.getDouble("pourcentage"));
                list.add(item);
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        return list;
    }
}
