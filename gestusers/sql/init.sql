-- Script d'initialisation de la base de données gestusers4
-- Exécutez ce script une seule fois avant de démarrer l'application.

CREATE DATABASE IF NOT EXISTS gestusers4
    CHARACTER SET utf8mb4
    COLLATE utf8mb4_unicode_ci;

USE gestusers4;

CREATE TABLE IF NOT EXISTS utilisateurs (
    id       INT          NOT NULL AUTO_INCREMENT,
    nom      VARCHAR(100) NOT NULL,
    prenom   VARCHAR(100) NOT NULL,
    login    VARCHAR(100) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,
    PRIMARY KEY (id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- Données de test (optionnel)
INSERT IGNORE INTO utilisateurs (nom, prenom, login, password)
VALUES
    ('Dupont', 'Alice',   'adupont',  'alice123'),
    ('Martin', 'Bob',     'bmartin',  'bob456'),
    ('Leroy',  'Charlie', 'cleroy',   'charlie789');
