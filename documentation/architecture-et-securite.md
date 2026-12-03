# Architecture et sécurité — aperçu

Les éléments ci-dessous proviennent d’une lecture statique de l’archive Android du 16 octobre 2026 et d’une revue réalisée le 23 novembre. Ils ne certifient pas l’état de la version actuelle ni le fonctionnement complet en production.

## Stockage et accès

La version examinée utilise SQLCipher pour les données locales, Android Keystore pour la protection des clés et AES-GCM pour les pièces jointes. La revue a observé une dérivation de PIN avec PBKDF2-HMAC-SHA256 et une limitation des tentatives.

## Communications

Le client ERP examiné impose HTTPS. La revue décrit des échanges P2P utilisant libsignal, des enveloppes de relais signées et un relais BLE. Le code consulté contient des préclés Kyber et des configurations WireGuard. Une connexion mobile peut servir de transport ; cela ne démontre pas l’existence d’un protocole de tunnel propre à la 5G ni que tous les échanges sont post-quantiques.

## Limites et points de suivi

La revue a signalé un point à vérifier dans la frontière de confiance de l’authentification biométrique entre applications sœurs, ainsi qu’un identifiant BLE stable. Son périmètre ne comprenait pas de test sur téléphone ou de test réseau en direct. L’état actuel de ces points doit être confirmé. Cette documentation n’est pas une certification de sécurité.
