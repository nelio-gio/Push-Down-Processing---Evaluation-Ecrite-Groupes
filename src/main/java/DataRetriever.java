import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class DataRetriever {


    // Méthode pour la requête c) Coût de réparation par marque et par mécanicien

    public List<CoutReparationParMarque> getCoutReparationParMarqueEtMecanicien() {

        List<CoutReparationParMarque> list = new ArrayList<>();

        try (Connection connection = DBConnection.getConnection()) {

            PreparedStatement preparedStatement = connection.prepareStatement(
                    "SELECT " +
                            "    mv_dist.marque, " +
                            "    m.nom AS nom_mecanicien, " +
                            "    COALESCE(SUM(r.cout), 0) AS cout_reparation " +
                            "FROM " +
                            "    (SELECT DISTINCT marque FROM Modele_voiture) mv_dist " +
                            "    CROSS JOIN Mecanicien m " +
                            "    LEFT JOIN Reparation r " +
                            "        ON r.id_mecanicien = m.id " +
                            "        AND r.id_modele_voiture IN ( " +
                            "            SELECT id FROM Modele_voiture WHERE marque = mv_dist.marque " +
                            "        ) " +
                            "GROUP BY mv_dist.marque, m.nom " +
                            "ORDER BY mv_dist.marque, m.nom"
            );

            ResultSet resultSet = preparedStatement.executeQuery();

            while (resultSet.next()) {
                CoutReparationParMarque item = new CoutReparationParMarque();
                item.setMarque(resultSet.getString("marque"));
                item.setNomMecanicien(resultSet.getString("nom_mecanicien"));
                item.setCoutReparation(resultSet.getDouble("cout_reparation"));
                list.add(item);
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        return list;
    }


    // Méthode pour la requête d) Mécanicien avec le moins de revenus (1 seule ligne)

    public MecanicienCout getMecanicienMoinsRentable() {

        MecanicienCout result = null;

        try (Connection connection = DBConnection.getConnection()) {

            PreparedStatement preparedStatement = connection.prepareStatement(
                    "SELECT " +
                            "    m.nom AS mecanicien, " +
                            "    COALESCE(SUM(r.cout), 0) AS cout_reparation_rapporte " +
                            "FROM Mecanicien m " +
                            "LEFT JOIN Reparation r ON r.id_mecanicien = m.id " +
                            "GROUP BY m.nom " +
                            "ORDER BY cout_reparation_rapporte ASC " +
                            "LIMIT 1"
            );

            ResultSet resultSet = preparedStatement.executeQuery();

            if (resultSet.next()) {
                result = new MecanicienCout();
                result.setMecanicien(resultSet.getString("mecanicien"));
                result.setCoutReparationRapporte(resultSet.getDouble("cout_reparation_rapporte"));
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        return result;
    }
}