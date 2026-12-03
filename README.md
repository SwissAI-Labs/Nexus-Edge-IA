# Nexus Edge AI — extraits techniques

Nexus Edge AI est une application Android de saisie intelligente pensée pour les usages de terrain. Elle explore notamment la saisie vocale, la préparation de rapports, l’analyse d’images et le fonctionnement hors ligne.

Ce dépôt de présentation contient **deux extraits de code Kotlin**, issus d’une version de développement du 16 octobre 2026. Ils illustrent des aspects limités du projet ; ils ne constituent ni une application complète, ni une démonstration exécutable autonome.

## Extraits présentés

### Validation d’un rapport importé

[`ReportImportPolicy.kt`](extraits/ReportImportPolicy.kt) montre une étape de préparation d’un objet JSON : vérification de la présence d’au moins un champ attendu, contrôle de l’identifiant et des durées, puis marquage de l’import. Le fichier utilise `org.json` et dépend de son environnement d’intégration.

Il s’agit d’une validation partielle, pas d’une garantie que tout rapport importé est sûr ou complet.

### Disponibilité de la reconnaissance vocale

[`SpeechAvailability.kt`](extraits/SpeechAvailability.kt) représente plusieurs états possibles de disponibilité des modèles vocaux et prépare un libellé récapitulatif. Cet extrait ne contient pas le moteur vocal ni le code d’interface.

## Ce qui n’est pas inclus

L’application, son interface et son design, les modèles d’IA, l’intégration Android complète, les autres modules, les données utilisateur et les secrets ne sont pas inclus. Les extraits sont présentés pour lecture ; aucun test d’exécution n’a été effectué dans ce dépôt.

## État du projet

Nexus Edge AI est en développement. Des essais sur le terrain et des ajustements de l’identification biométrique restent à réaliser. Les extraits ci-dessus proviennent d’une version datée et ne représentent pas nécessairement l’état le plus récent de l’application.

## Contact

[Prénom Nom] · [Adresse e-mail]

Disponible pour échanger sur des projets d’IA et de logiciels destinés aux professionnels de terrain.
