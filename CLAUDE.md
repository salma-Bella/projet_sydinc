# Projet Syndic de Copropriété

## Résumé
Application de gestion pour société de syndic de copropriété développée en Java (JavaFX + JDBC). Elle permet la gestion complète des résidences, lots, copropriétaires, budgets, appels de fonds, encaissements, dépenses et impayés.

## Contraintes Techniques
- **Langage** : Java 21
- **Architecture** : Maven, JavaFX (FXML + Scene Builder), JDBC (pas d'ORM/JPA), MySQL.
- **Organisation** : Architecture en couches (model, dao, service, controller, view).
- **Règles métier** : Transactions SQL atomiques, mots de passe hachés (BCrypt), export PDF/CSV.
- **Normes** : Calculs financiers en `BigDecimal`, règles fonctionnelles strictes (tantièmes, pénalités, validation dépenses).

## Plan Complet des Phases
1. **Initialisation** : Création du `CLAUDE.md`, structure du projet, et validation du plan.
2. **Modèle de données** : Schéma SQL (`schema.sql` et `seed.sql`) avec les relations entre résidences, lots, copropriétaires, comptes et opérations.
3. **Infrastructure** : Structure Maven, configuration JDBC et classe de connexion (`DBConnection`).
4. **Couche Model & DAO** : Entités Java et classes d'accès aux données avec gestion des transactions SQL.
5. **Couche Service** : Implémentation des règles métier (répartition charges, calcul pénalités, mutations, imputation paiements).
6. **Authentification** : Gestion des utilisateurs, hachage BCrypt et accès par rôles (RBAC).
7. **Interfaces (GUI)** : Développement des vues FXML et leurs contrôleurs (un écran par un).
8. **Rapports** : Exportation des données en PDF et CSV.
9. **Tests & Finalisation** : Tests unitaires/fonctionnels et préparation des livrables (rapport, vidéo).

---
*Note : Seul le `cahier-des-charges.md` est la source de vérité pour les fonctionnalités.*
