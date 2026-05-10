# MoviesApp

Application Android qui affiche des films populaires via [The Movie Database (TMDB)](https://www.themoviedb.org/), les détails d’un film, la bande-annonce (lecture WebView / YouTube embed) et une carte Google Maps avec la localisation.

## Fonctionnalités

- Liste des films populaires TMDB avec recherche locale (filtre sur le titre)
- Écran détail : synopsis, affiche, bande-annonce
- Lecteur vidéo intégré (WebView)
- Carte (Google Maps) et permissions de localisation

## Prérequis

- [Android Studio](https://developer.android.com/studio) (AGP & Gradle gérés par le projet)
- SDK Android **31+** (app `minSdk 31`)
- Compte développeur **TMDB** et clé API
- Projet **Google Cloud** avec **Maps SDK for Android** activé et clé API restreinte

## Configuration des clés API (obligatoire)

Les secrets ne sont **pas** dans le dépôt. Ils viennent de `local.properties` (fichier ignoré par Git), à la racine du projet.

1. Ouvrez ou créez `local.properties` (Android Studio le génère souvent avec `sdk.dir` seulement).
2. Ajoutez vos clés (voir aussi `local.properties.example`) :

```properties
TMDB_API_KEY=votre_cle_themoviedb
GOOGLE_MAPS_API_KEY=votre_cle_google_maps
```

Gradle injecte la clé TMDB dans `BuildConfig.TMDB_API_KEY` et la clé Maps dans le manifeste au moment du build.

Sans ces propriétés, la compilation peut réussir mais les appels réseau / la carte ne fonctionneront pas.

## Build & exécution

```bash
./gradlew assembleDebug
```

Ou : **Run** dans Android Studio sur un émulateur ou un appareil physique.

## Stack technique

- Java, AndroidX (AppCompat, Material, ConstraintLayout, RecyclerView)
- [Volley](https://github.com/google/volley) pour les requêtes HTTP JSON
- [Glide](https://github.com/bumptech/glide) pour le chargement d’images
- [ExoPlayer](https://github.com/google/ExoPlayer) (dépendance présente dans le module)
- Google Play Services : Maps, Location

## Sécurité

- Ne commitez pas `local.properties`, keystores (`.jks`, `.keystore`) ni de fichiers contenant des clés.
- Si une clé a déjà été poussée sur GitHub par erreur, **révoquez-la** et **créez-en une nouvelle** (TMDB + Google Cloud Console).
- Pour la production, restreignez la clé Maps (empreinte SHA-1 + package) et surveillez les quotas.

## Licence

Projet personnel / éducatif — adaptez la licence selon vos besoins.

---

Dépôt : [github.com/mohcinekh1/Movie](https://github.com/mohcinekh1/Movie)
