    --K3 — a) Nombre de pièces vendues par marque et modèle (0 si aucune vente):
    SELECT
        mv.marque,
        mv.modele,
        COALESCE(SUM(v.quantite), 0) AS nbre_pieces_vendus
    FROM Modele_voiture mv
             LEFT JOIN Piece_auto pa ON pa.id_modele_voiture = mv.id
             LEFT JOIN Vente v ON v.id_piece_auto = pa.id
    GROUP BY mv.marque, mv.modele
    ORDER BY mv.marque, mv.modele;



    --K3 — b) Nombre total par marque — UNE SEULE LIGNE:
    SELECT
        COALESCE(SUM(CASE WHEN mv.marque = 'KIA'    THEN v.quantite ELSE 0 END), 0) AS nbre_piece_kia,
        COALESCE(SUM(CASE WHEN mv.marque = 'DAEWOO' THEN v.quantite ELSE 0 END), 0) AS nbre_piece_daewoo
    FROM Vente v
             JOIN Piece_auto pa ON v.id_piece_auto = pa.id
             JOIN Modele_voiture mv ON pa.id_modele_voiture = mv.id;



    --K3 — c) Pourcentage de ventes par marque AVANT le 1er janvier 2026:
    SELECT
        mv.marque,
        ROUND(
                100.0 * SUM(v.quantite) / NULLIF(
                        (SELECT SUM(v2.quantite) FROM Vente v2 WHERE v2."date" < '2026-01-01'),
                        0
                                          ),
                2
        ) AS pourcentage
    FROM Vente v
             JOIN Piece_auto pa ON v.id_piece_auto = pa.id
             JOIN Modele_voiture mv ON pa.id_modele_voiture = mv.id
    WHERE v."date" < '2026-01-01'
    GROUP BY mv.marque
    ORDER BY mv.marque;