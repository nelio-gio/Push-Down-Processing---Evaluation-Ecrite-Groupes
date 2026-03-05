    --K2 — a) Nombre de pièces vendues par marque:
    SELECT
        mv.marque,
        SUM(v.quantite) AS nbre_pieces
    FROM Modele_voiture mv
             JOIN Piece_auto pa ON pa.id_modele_voiture = mv.id
             JOIN Vente v ON v.id_piece_auto = pa.id
    GROUP BY mv.marque
    ORDER BY mv.marque;



    --K2 — b) Nombre de pièces par modèle — UNE SEULE LIGNE:
    SELECT
        SUM(CASE WHEN mv.modele = 'GETZ'    THEN v.quantite ELSE 0 END) AS nbre_pieces_getz,
        SUM(CASE WHEN mv.modele = 'PRIDE'   THEN v.quantite ELSE 0 END) AS nbre_pieces_pride,
        SUM(CASE WHEN mv.modele = 'LACETTI' THEN v.quantite ELSE 0 END) AS nbre_pieces_lacetti
    FROM Vente v
             JOIN Piece_auto pa ON v.id_piece_auto = pa.id
             JOIN Modele_voiture mv ON pa.id_modele_voiture = mv.id;



    --K2 — c) Prix total des pièces vendues pour KIA:
    SELECT
        SUM(pa.prix * v.quantite) AS prix_total
    FROM Vente v
             JOIN Piece_auto pa ON v.id_piece_auto = pa.id
             JOIN Modele_voiture mv ON pa.id_modele_voiture = mv.id
    WHERE mv.marque = 'KIA';