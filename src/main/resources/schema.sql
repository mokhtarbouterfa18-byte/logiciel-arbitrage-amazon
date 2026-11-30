CREATE TABLE IF NOT EXISTS produit (
    id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    nom VARCHAR(100) NOT NULL,
    code_ean VARCHAR(13) NOT NULL CHECK (code_ean ~ '^([0-9]{8}|[0-9]{13})$'),
    magasin VARCHAR(100) NOT NULL,
    date_achat DATE NOT NULL,
    prix_achat NUMERIC(10,2) NOT NULL CHECK (prix_achat > 0),
    prix_vente_estime NUMERIC(10,2) NOT NULL CHECK (prix_vente_estime >= 0),
    frais_fba NUMERIC(10,2) NOT NULL CHECK (frais_fba >= 0),
    frais_transport_stockage NUMERIC(10,2) NOT NULL CHECK (frais_transport_stockage >= 0),
    commission NUMERIC(5,4) NOT NULL DEFAULT 0.15 CHECK (commission BETWEEN 0 AND 1),
    unites_achetees INTEGER NOT NULL CHECK (unites_achetees > 0),
    unites_vendues INTEGER NOT NULL DEFAULT 0 CHECK (unites_vendues >= 0),
    statut VARCHAR(20) NOT NULL DEFAULT 'A_ENVOYER' CHECK (statut IN ('A_ENVOYER', 'ENVOYE', 'EN_VENTE', 'VENDU', 'PROBLEME')),
    notes TEXT,
    CONSTRAINT vendues_max_achetees CHECK (unites_vendues <= unites_achetees)
    );