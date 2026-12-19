# ISMAGI — Kotlin et Android XML · Travaux pratiques (TP01 → TP14)

Un seul dépôt Gradle qui regroupe les 14 TP du cours.

| TP | Sujet | Où |
|----|-------|----|
| 01 | Premiers programmes Kotlin | `console/src/main/kotlin/tp01` |
| 02 | Structures de contrôle et fonctions | `console/src/main/kotlin/tp02` |
| 03 | Classes, objets et héritage | `console/src/main/kotlin/tp03` |
| 04 | Première application (carte étudiante) | `app/.../tp04` |
| 05 | Layouts et widgets (tableau de bord) | `app/.../tp05` |
| 06 | Accueil et navigation entre Activities | `app/.../tp06` (écran de lancement) |
| 07 | Gestion des événements (compteur) | `app/.../tp07` |
| 08 | Formulaire d'inscription et validation | `app/.../tp08` |
| 09 | Activities et Intents (profil) | `app/.../tp09` |
| 10 | ListView et BaseAdapter (groupes) | `app/.../tp10` |
| 11 | RecyclerView (catalogue) | `app/.../tp11` |
| 12 | Ressources, styles, Material Design | `app/.../tp12` |
| 13 | Canvas et vue personnalisée (progression) | `app/.../tp13` |
| 14 | Stockage local (préférences + fichier) | `app/.../tp14` |

`app/...` = `app/src/main/java/com/ismagi/tp/`. Les layouts sont dans `app/src/main/res/layout/` (`activity_tpNN.xml`).

## Ouvrir le projet

1. Android Studio (Ladybug ou plus récent, JDK 17) → **File → Open** → dossier du dépôt.
2. Attendre la synchronisation Gradle (connexion internet nécessaire la première fois).
3. **Application Android (TP04 à TP14)** : choisir la configuration `app`, puis Run ▶ sur un émulateur ou un téléphone. L'accueil (TP06) liste tous les TP.
4. **Console (TP01 à TP03)** : ouvrir `console/src/main/kotlin/tpNN/Main.kt` et cliquer sur le triangle vert à gauche de `fun main()`. Un menu permet de choisir l'exercice ; saisir les valeurs dans la console Run.

En ligne de commande (Gradle 8.9 installé) : `gradle :console:build` et `gradle :app:assembleDebug` (APK dans `app/build/outputs/apk/debug/`). Le script `gradlew` n'est pas inclus : lancer une fois `gradle wrapper --gradle-version 8.9` pour le générer, puis le versionner si souhaité.

## Pousser sur GitHub

```bash
git init -b main
git add .
git commit -m "TP01 à TP14"
git remote add origin https://github.com/<utilisateur>/ismagi-kotlin-tp.git
git push -u origin main
```

Le workflow `.github/workflows/build.yml` compile les deux modules à chaque push et publie l'APK debug en artefact.

## Remarques

- Package Android : `com.ismagi.tp`, minSdk 24, compileSdk 35 (RecyclerView 1.4.0 du TP11 l'exige).
- Bonus intégrés : TP01 (remise 10 %), TP02 (min/max), TP03 (`Personne` abstraite, option 4 du menu), TP07 (+5 et plafond 100), TP13 (bouton Réinitialiser, arc vert à 100 %).
- TP03 : chaque exercice a son sous-package (`ex1`, `ex2`, `ex3`, `ex3bonus`) car `Etudiant` et `Personne` y sont redéfinis.
