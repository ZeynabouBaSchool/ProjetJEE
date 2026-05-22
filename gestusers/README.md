# gestusers4 — Gestion des utilisateurs avec persistance MySQL

Version 4 du projet gestusers, ajout de la persistance des données via MySQL/JDBC.

## Différences par rapport à gestusers3

| Fichier | Changement |
|---|---|
| `dao/UtilisateurDao.java` | Remplace ArrayList en mémoire par JDBC + pool de connexions JNDI |
| `META-INF/context.xml` | **Nouveau** — Déclare la datasource JNDI pour Tomcat |
| `WEB-INF/web.xml` | Mis à jour Jakarta EE 6 + `<resource-ref>` pour la datasource |
| `WEB-INF/modifierUtilisateur.jsp` | Correction du `<input hidden id>` manquant + faute "Prnom" |
| `sql/init.sql` | **Nouveau** — Script de création de la BDD et table |

## Prérequis

- Tomcat 10+ (Jakarta EE)
- MySQL 8+
- Driver JDBC : `mysql-connector-j-X.X.X.jar` à placer dans `WEB-INF/lib/` ou `$TOMCAT_HOME/lib/`

## Installation

### 1. Créer la base de données

```sql
-- Exécuter dans MySQL :
source sql/init.sql
```

### 2. Configurer la connexion

Modifier `META-INF/context.xml` avec vos identifiants MySQL :

```xml
url="jdbc:mysql://localhost:3306/gestusers4?..."
username="votre_user"
password="votre_password"
```

### 3. Déployer sur Tomcat

Copier le `.war` dans `$TOMCAT_HOME/webapps/` et démarrer Tomcat.

## Structure de la table

```sql
CREATE TABLE utilisateurs (
    id       INT AUTO_INCREMENT PRIMARY KEY,
    nom      VARCHAR(100) NOT NULL,
    prenom   VARCHAR(100) NOT NULL,
    login    VARCHAR(100) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL
);
```
