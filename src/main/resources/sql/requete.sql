
    --K1 — Requête a) Nombre de réparations par marque et modèle:
SELECT
    mv.marque,
    mv.modele,
    COUNT(r.id) AS nbre_reparation
FROM Modele_voiture mv
         LEFT JOIN Reparation r ON r.id_modele_voiture = mv.id
GROUP BY mv.marque, mv.modele
ORDER BY mv.marque, mv.modele;



    --K1 — Requête b) Pourcentage par modèle — EN UNE SEULE LIGNE:
    SELECT
        ROUND(100.0 * COUNT(CASE WHEN mv.modele = 'RANGER'  THEN 1 END) / NULLIF(COUNT(*), 0), 2) AS nbre_reparation_ranger,
        ROUND(100.0 * COUNT(CASE WHEN mv.modele = 'EVEREST' THEN 1 END) / NULLIF(COUNT(*), 0), 2) AS nbre_reparation_everest,
        ROUND(100.0 * COUNT(CASE WHEN mv.modele = 'YUKON'   THEN 1 END) / NULLIF(COUNT(*), 0), 2) AS nbre_reparation_yukon,
        ROUND(100.0 * COUNT(CASE WHEN mv.modele = 'RAM'     THEN 1 END) / NULLIF(COUNT(*), 0), 2) AS nbre_reparation_ram
    FROM Reparation r
             JOIN Modele_voiture mv ON r.id_modele_voiture = mv.id;



    --K1 — Requête c) Coût par marque ET mécanicien (toutes les combinaisons, même à 0):
    SELECT
        mv_dist.marque,
        m.nom AS nom_mecanicien,
        COALESCE(SUM(r.cout), 0) AS cout_reparation
    FROM
        (SELECT DISTINCT marque FROM Modele_voiture) mv_dist
            CROSS JOIN Mecanicien m
            LEFT JOIN Reparation r
                      ON r.id_mecanicien = m.id
                          AND r.id_modele_voiture IN (
                              SELECT id FROM Modele_voiture WHERE marque = mv_dist.marque
                          )
    GROUP BY mv_dist.marque, m.nom
    ORDER BY mv_dist.marque, m.nom;



    --K1 — Requête d) Mécanicien avec le moins de revenus — 1 SEULE LIGNE:
    SELECT
        m.nom AS mecanicien,
        COALESCE(SUM(r.cout), 0) AS cout_reparation_rapporte
    FROM Mecanicien m
             LEFT JOIN Reparation r ON r.id_mecanicien = m.id
    GROUP BY m.nom
    ORDER BY cout_reparation_rapporte ASC
    LIMIT 1;