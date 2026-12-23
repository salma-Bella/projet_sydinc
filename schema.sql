-- Script de création de la base de données
-- Projet Syndic de Copropriété

CREATE DATABASE IF NOT EXISTS syndic_db;
USE syndic_db;

-- 1. Utilisateurs
CREATE TABLE utilisateur (
    id INT AUTO_INCREMENT PRIMARY KEY,
    identifiant VARCHAR(50) NOT NULL UNIQUE,
    password_hash VARCHAR(255) NOT NULL,
    role ENUM('ADMIN', 'GESTIONNAIRE', 'PRESIDENT') NOT NULL
);

-- 2. Résidences
CREATE TABLE residence (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nom VARCHAR(100) NOT NULL,
    adresse VARCHAR(255),
    ville VARCHAR(100),
    total_tantiemes INT NOT NULL
);

-- 3. Copropriétaires
CREATE TABLE coproprietaire (
    id INT AUTO_INCREMENT PRIMARY KEY,
    cin VARCHAR(20) NOT NULL UNIQUE,
    nom VARCHAR(50) NOT NULL,
    prenom VARCHAR(50) NOT NULL,
    telephone VARCHAR(20),
    email VARCHAR(100),
    adresse VARCHAR(255)
);

-- 4. Lots et Propriétés
CREATE TABLE lot (
    id INT AUTO_INCREMENT PRIMARY KEY,
    numero VARCHAR(10) NOT NULL,
    etage INT,
    surface DECIMAL(10,2),
    tantiemes INT NOT NULL,
    residence_id INT NOT NULL,
    CONSTRAINT fk_lot_residence FOREIGN KEY (residence_id) REFERENCES residence(id),
    CONSTRAINT unique_lot_residence UNIQUE (numero, residence_id)
);

CREATE TABLE propriete (
    id INT AUTO_INCREMENT PRIMARY KEY,
    lot_id INT NOT NULL,
    coproprietaire_id INT NOT NULL,
    date_debut DATE NOT NULL,
    date_fin DATE,
    CONSTRAINT fk_prop_lot FOREIGN KEY (lot_id) REFERENCES lot(id),
    CONSTRAINT fk_prop_copro FOREIGN KEY (coproprietaire_id) REFERENCES coproprietaire(id)
);

-- 5. Clés de répartition
CREATE TABLE cle_repartition (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nom VARCHAR(50) NOT NULL,
    residence_id INT NOT NULL,
    CONSTRAINT fk_cle_residence FOREIGN KEY (residence_id) REFERENCES residence(id)
);

CREATE TABLE lot_cle (
    lot_id INT NOT NULL,
    cle_repartition_id INT NOT NULL,
    tantiemes_cle INT NOT NULL,
    PRIMARY KEY (lot_id, cle_repartition_id),
    CONSTRAINT fk_lc_lot FOREIGN KEY (lot_id) REFERENCES lot(id),
    CONSTRAINT fk_lc_cle FOREIGN KEY (cle_repartition_id) REFERENCES cle_repartition(id)
);

-- 6. Comptabilité
CREATE TABLE budget (
    id INT AUTO_INCREMENT PRIMARY KEY,
    residence_id INT NOT NULL,
    annee INT NOT NULL,
    poste_depense VARCHAR(100) NOT NULL,
    montant_total DECIMAL(19,2) NOT NULL,
    CONSTRAINT fk_budget_residence FOREIGN KEY (residence_id) REFERENCES residence(id)
);

CREATE TABLE appel_fond (
    id INT AUTO_INCREMENT PRIMARY KEY,
    lot_id INT NOT NULL,
    montant DECIMAL(19,2) NOT NULL,
    date_echeance DATE NOT NULL,
    statut ENUM('NON_PAYE', 'PARTIEL', 'PAYE') DEFAULT 'NON_PAYE',
    CONSTRAINT fk_appel_lot FOREIGN KEY (lot_id) REFERENCES lot(id)
);

CREATE TABLE paiement (
    id INT AUTO_INCREMENT PRIMARY KEY,
    lot_id INT NOT NULL,
    montant DECIMAL(19,2) NOT NULL,
    date_paiement DATE NOT NULL,
    mode_paiement ENUM('ESPECES', 'CHEQUE', 'VIREMENT') NOT NULL,
    est_valide BOOLEAN DEFAULT TRUE,
    CONSTRAINT fk_paiement_lot FOREIGN KEY (lot_id) REFERENCES lot(id)
);

CREATE TABLE imputation (
    id INT AUTO_INCREMENT PRIMARY KEY,
    paiement_id INT NOT NULL,
    appel_fond_id INT NOT NULL,
    montant_impute DECIMAL(19,2) NOT NULL,
    CONSTRAINT fk_imp_paiement FOREIGN KEY (paiement_id) REFERENCES paiement(id),
    CONSTRAINT fk_imp_appel FOREIGN KEY (appel_fond_id) REFERENCES appel_fond(id)
);

CREATE TABLE depense (
    id INT AUTO_INCREMENT PRIMARY KEY,
    residence_id INT NOT NULL,
    fournisseur_nom VARCHAR(100) NOT NULL,
    montant DECIMAL(19,2) NOT NULL,
    categorie VARCHAR(50) NOT NULL,
    date_validation DATE,
    valide_par_president BOOLEAN DEFAULT FALSE,
    CONSTRAINT fk_dep_residence FOREIGN KEY (residence_id) REFERENCES residence(id)
);

CREATE TABLE compte (
    id INT AUTO_INCREMENT PRIMARY KEY,
    residence_id INT NOT NULL,
    type_compte ENUM('CAISSE', 'BANQUE', 'TRAVAUX') NOT NULL,
    solde DECIMAL(19,2) DEFAULT 0.00,
    CONSTRAINT fk_compte_residence FOREIGN KEY (residence_id) REFERENCES residence(id)
);
