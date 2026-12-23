# Sujet 1 : Application de gestion de syndic de copropriété

> ⚠️ SEULE SOURCE DE VÉRITÉ DU PROJET. Ne rien ajouter qui ne figure pas ici.

## 1. Objectif du projet
Développer une application de bureau qui permet à une société de syndic de gérer les résidences en copropriété dont elle a la charge : lots et copropriétaires, budget et appels de fonds, encaissements, dépenses, trésorerie, impayés et relances. L'application doit calculer exactement la part de chaque copropriétaire selon ses tantièmes et conserver l'historique de toutes les opérations.

Technologies imposées : **Java + JavaFX (écrans FXML)**, base relationnelle **MySQL ou PostgreSQL** accessible en **JDBC**. Projet en groupes de 2 à 3 étudiants.

## 2. Fonctionnalités principales

### Gestion des utilisateurs
- **Authentification** : connexion par identifiant et mot de passe ; mot de passe stocké haché.
- **Rôles** :
  - **Administrateur** : gère les utilisateurs, les résidences et les paramètres (seuils, taux, délais).
  - **Gestionnaire** : réalise les opérations courantes des résidences qui lui sont affectées.
  - **Président du conseil syndical** : consulte les comptes de sa résidence et valide les dépenses importantes.

### Gestion des résidences et des lots
- **Résidences** : ajout, modification et consultation (nom, adresse, ville, nombre total de tantièmes).
- **Lots** : appartements, parkings et locaux commerciaux — numéro, étage, surface, tantièmes.
- **Clés de répartition** : clés spéciales (ex. ascenseur, parking souterrain) ne concernant qu'une partie des lots, avec leurs propres tantièmes.

### Gestion des copropriétaires
- **Fiche** : CIN, nom, prénom, téléphone, e-mail, adresse.
- **Historique de propriété** : savoir qui était propriétaire de chaque lot à une date donnée.
- **Mutation** : enregistrer la vente d'un lot à un nouveau propriétaire.
- **Recherche** : par nom, CIN ou numéro de lot.

### Budget et appels de fonds
- **Budget prévisionnel** : saisie du budget annuel par poste (gardiennage, nettoyage, électricité, ascenseur, etc.).
- **Appels de fonds** : génération automatique des appels trimestriels et des échéances de chaque lot.
- **Fonds de travaux** : appel séparé d'une part du budget réservée aux gros travaux.

### Encaissements
- **Saisie des paiements** : espèces, chèque ou virement, avec impression d'un reçu en PDF.
- **Imputation** : affectation automatique de chaque paiement aux échéances dues.
- **Chèques rejetés** : annulation du paiement concerné et réouverture des échéances.

### Dépenses et fournisseurs
- **Fournisseurs** : prestataires (entretien, plomberie, ascenseur, sécurité, etc.).
- **Saisie des dépenses** : montant, date, catégorie, fournisseur, clé de répartition.
- **Circuit de validation** : saisie → soumise → validée → payée.

### Trésorerie
- **Comptes** : caisse, compte bancaire et compte du fonds de travaux, par résidence.
- **Mouvements et soldes** : historique des entrées/sorties, solde de chaque compte.

### Impayés et relances
- **Liste des impayés** : copropriétaires débiteurs, montant dû, ancienneté de la dette.
- **Relances** : lettres de relance en PDF selon le niveau de retard.
- **Pénalités de retard** : calcul automatique en fin de mois.

### Tableau de bord et rapports
- **Tableau de bord** : taux de recouvrement, total des impayés, solde de trésorerie, dépenses du mois, avec graphiques.
- **Relevé de compte** : historique des échéances et paiements d'un copropriétaire.
- **Rapports exportables** : état des dépenses par poste et situation de trésorerie, en PDF ou CSV.

### Fonctionnalités optionnelles (bonus)
- **Réclamations** : déclaration et suivi des incidents (fuite, panne d'ascenseur…) avec priorité et délai de traitement.
- **Assemblées générales** : convocation, feuille de présence, procurations, votes pondérés par les tantièmes, procès-verbal.
- **Clôture d'exercice** : verrouillage de l'année écoulée et report des soldes sur l'année suivante.

## 3. Règles fonctionnelles

### Saisie et validation des données
- Champs obligatoires : CIN du copropriétaire, numéro et tantièmes d'un lot, montant et date d'un paiement ou d'une dépense.
- Tantièmes et montants : nombres strictement positifs. Montants en **2 décimales exactes** (DECIMAL en base, **BigDecimal** en Java).
- CIN unique ; numéro de lot unique dans une même résidence.

### Répartition des charges
- La somme des tantièmes des lots doit être égale au total déclaré de la résidence. Sinon : **génération des appels de fonds bloquée**, écart affiché.
- **Part d'un lot = montant à répartir × tantièmes du lot ÷ total des tantièmes.**
  - Exemple : budget annuel 120 000 DH → appel trimestriel 30 000 DH ; lot de 45/1000 tantièmes → échéance de 1 350,00 DH.
- Arrondi au centime ; l'**écart d'arrondi est ajouté au lot qui a le plus de tantièmes** (à égalité, au premier lot) pour que la somme des parts soit exactement le montant réparti.
  - Exemple : 100,00 DH entre 3 lots identiques → 33,34 / 33,33 / 33,33 DH.
- Une charge sur **clé spéciale** n'est répartie qu'entre les lots de cette clé (ex. 6 000 DH d'ascenseur entre lots de 10/20/30/40 tantièmes → 600/1 200/1 800/2 400 DH ; les autres lots ne paient rien).

### Propriété et mutation
- À une date donnée, un lot a **exactement un propriétaire** ; les périodes ne se chevauchent pas. Un copropriétaire peut avoir plusieurs lots.
- Lors d'une vente : échéances **antérieures** à la mutation → dues par l'ancien ; **suivantes** → par le nouveau.
- Mutation **refusée** si l'ancien propriétaire doit encore de l'argent sur ce lot, **sauf dérogation de l'administrateur avec motif enregistré**.

### Paiements et imputation
- Imputation sur les échéances non réglées **de la plus ancienne à la plus récente**.
  - Exemple : 2 échéances de 1 350 DH, paiement de 2 000 DH → 1re soldée, 2e à 650 DH, reste 700 DH.
- Paiement partiel autorisé. Paiement supérieur au dû → **avoir**, utilisé automatiquement sur les prochaines échéances.
- Un chèque reste « **en attente** » jusqu'à encaissement. S'il est rejeté : imputations annulées, échéances redeviennent dues, **frais de rejet** (ex. 100 DH) ajoutés au compte du copropriétaire.

### Impayés, relances et pénalités
- Fin de mois : **pénalité de 1 %** du restant dû sur chaque échéance en retard de **plus de 30 jours**. Total des pénalités d'une échéance **plafonné à 10 %** de son montant initial. **Aucune pénalité sur une pénalité.**
  - Exemple : échéance de 1 350 DH au 31 janvier → rien fin février (28 j), 13,50 DH fin mars, 13,50 DH fin avril. Relancer le calcul d'avril ne crée pas de doublon.
- Relances à **15 jours** (rappel), **30 jours** (relance), **60 jours** (mise en demeure) après l'échéance. Même relance jamais émise deux fois ; arrêt dès que l'échéance est payée.

### Dépenses et trésorerie
- Dépense > **5 000 DH** : validation par le président du conseil syndical avant paiement. Au-delà de **20 000 DH** : au moins **deux devis** enregistrés.
- Paiement d'une dépense **refusé** si le solde du compte choisi est insuffisant.
- Le fonds de travaux ne paie que des dépenses de catégorie « **Travaux** ».
- Exercice clôturé → échéances, paiements et dépenses **plus modifiables**.

### Restrictions et gestion des erreurs
- Champs obligatoires renseignés ; messages d'erreur clairs (ex. « Le montant est obligatoire »).
- Toute suppression → confirmation. Un élément avec historique (paiements, mouvements) **ne peut pas être supprimé**, seulement archivé.
- Les messages techniques (erreurs SQL, exceptions) ne sont **jamais affichés** à l'utilisateur : journalisés dans un fichier log.
- Opérations multi-tables (paiement+imputations, mutation, validation) en **une seule transaction SQL**.
- **Seuils, taux et délais modifiables dans les paramètres** de l'application, jamais en dur dans le code.

## 4. Livrables
- **Projet** : code source Java complet (classes, FXML, CSS, bibliothèques/pom.xml) ; script SQL de création de la base + script de données de test réalistes ; README (installation, lancement, comptes de test de chaque rôle).
- **Format** : archive `EFM_Syndic_Nom1_Nom2_Nom3.zip`.
- **Rapport PDF** : page de garde, introduction, analyse et conception (cas d'utilisation, classes, MCD/MLD), architecture technique, règles fonctionnelles (réalisée ? comment ?), présentation des écrans (capture + rôle, utilisateur, champs, actions, règles contrôlées + capture des messages d'erreur), répartition du travail, difficultés/solutions, conclusion.
- **Vidéo de démo MP4 (3–5 min)** : connexion, fonctionnalités principales, au moins un cas où une règle bloque une opération avec message affiché, commentée à l'oral ou sous-titrée.
- **Dépôt** : dossier Classroom, archive `EFM_Syndic_Nom1_Nom2_Nom3.zip`.
