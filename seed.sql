-- Données de test pour le projet Syndic
USE syndic_db;

-- Utilisateurs (mdp: 'password123' haché avec BCrypt)
INSERT INTO utilisateur (identifiant, password_hash, role) VALUES
('admin', '$2a$12$R9h/cIPz0gi.URNNX3kh2OPST9/zBqqu3U.lK7/6e5fD1pZ5.tE2S', 'ADMIN'),
('gestionnaire1', '$2a$12$R9h/cIPz0gi.URNNX3kh2OPST9/zBqqu3U.lK7/6e5fD1pZ5.tE2S', 'GESTIONNAIRE'),
('president1', '$2a$12$R9h/cIPz0gi.URNNX3kh2OPST9/zBqqu3U.lK7/6e5fD1pZ5.tE2S', 'PRESIDENT');

-- Résidence
INSERT INTO residence (nom, adresse, ville, total_tantiemes) VALUES
('Résidence Les Pins', '10 Rue des Fleurs', 'Casablanca', 1000);

-- Copropriétaires
INSERT INTO coproprietaire (cin, nom, prenom, telephone, email, adresse) VALUES
('AB123456', 'Alami', 'Ahmed', '0600000001', 'ahmed.alami@email.com', 'Apt 1, Résidence Les Pins'),
('CD654321', 'Berrada', 'Fatima', '0600000002', 'fatima.berrada@email.com', 'Apt 2, Résidence Les Pins');

-- Lots
INSERT INTO lot (numero, etage, surface, tantiemes, residence_id) VALUES
('A1', 1, 80.50, 450, 1),
('A2', 1, 70.00, 550, 1);

-- Propriété
INSERT INTO propriete (lot_id, coproprietaire_id, date_debut) VALUES
(1, 1, '2023-01-01'),
(2, 2, '2023-01-01');

-- Compte
INSERT INTO compte (residence_id, type_compte, solde) VALUES
(1, 'BANQUE', 50000.00);
