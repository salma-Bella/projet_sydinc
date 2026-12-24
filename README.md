<<<<<<< HEAD
# Gestionnaire de Syndic de Copropriété

Application Java JavaFX de gestion d'une société de syndic pour les résidences en copropriété.

## Prérequis
- **Java 21** (ou version supérieure)
- **Maven 3.9+**
- **MySQL 8.0+**

## Installation

### 1. Base de données
```bash
# Créer la base
mysql -u root -p < schema.sql

# Ajouter les données de test
mysql -u root -p < seed.sql
```

### 2. Configuration
Modifier les paramètres de connexion dans `src/main/java/ma/projet/syndic/dao/DBConnection.java` :
```java
private static final String USER = "root";
private static final String PASSWORD = "ton_mot_de_passe";
```

### 3. Compilation
```bash
mvn clean compile
```

### 4. Lancement
```bash
mvn javafx:run
```

## Comptes de test

| Rôle | Identifiant | Mot de passe |
|------|-------------|--------------|
| ADMIN | admin | password123 |
| GESTIONNAIRE | gestionnaire1 | password123 |
| PRESIDENT | president1 | password123 |

## Structure du projet
```
src/
├── main/
│   ├── java/ma/projet/syndic/
│   │   ├── MainApp.java          # Point d'entrée JavaFX
│   │   ├── dao/                  # Accès aux données
│   │   ├── model/                # Entités métier
│   │   ├── service/              # Logique métier
│   │   └── controller/           # Contrôleurs FXML
│   └── resources/
│       ├── fxml/                 # Vues FXML
│       └── application.properties
└── test/
    └── java/ma/projet/syndic/service/CalculServiceTest.java
```

## Build & Packaging
```bash
mvn clean package
# Pour créer l'archive de déploiement :
mvn clean package -DskipTests
```
=======
# projet_sydinc
>>>>>>> 69e1f34b2a587464dd13e9aa5c5bc08b2b1a30c7
