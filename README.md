# Calculator — BE2 (S7 INF A3)

Projet développé en binôme pour le cours **Java for Graphical and Mobile Programming** à Centrale Lyon.

* **Auteurs :** Célia Garreau & Skander Kaidali
* **Enseignant :** Stéphane Derrode
* **Date de rendu :** 03/11/2026

---

## Présentation de l'Application

Cette application Android est une calculatrice fonctionnelle implémentant les opérations mathématiques de base ainsi que plusieurs fonctionnalités avancées, développée selon l'architecture **MVC (Model-View-Controller)** exigée.

**Fonctionnalités implémentées :**
*   **Clavier complet :** Chiffres de 0 à 9, point décimal, et quatre opérations fondamentales ($+$, $−$, $\times$, $\div$).
*   **Touches bonus (Advanced Ideas) :**
    *   `+/−` : Inverse le signe du nombre courant.
    *   `←` : Efface le dernier chiffre saisi (BackSpace).
    *   `C` : Remise à zéro complète.
    *   `H` : Accès à l'historique complet des calculs.
*   **Historique des calculs :** Un écran secondaire dédié (utilisant `Intent` et `ListView`) qui récapitule toutes les expressions validées durant la session (ex : `16 + 3 = 19`).
*   **Persistance des données :** L'application mémorise le dernier résultat via `SharedPreferences`, permettant de le retrouver au prochain lancement de l'application.
*   **Support de la rotation :** Les états et le résultat affiché survivent aux rotations de l'écran (grâce au mécanisme `Bundle` / `onSaveInstanceState`).
*   **Dark Mode :** Conception du design intégrant nativement les attributs Material Design (`?attr/colorSurface`, `?attr/colorOnSurface`) pour s'adapter automatiquement au thème sombre du système.

---

## Architecture du Projet (MVC)

Le code source a été conçu pour maintenir une séparation stricte des responsabilités :

1.  **Modèle (`CalculatorModel.java`) :** Classe Java pure hébergeant l'intégralité de la logique mathématique et la mémorisation de l'expression en cours, isolée de toute dépendance graphique `android.*`. Implémente `Serializable` pour la rotation d'écran.
2.  **Vue (`activity_main.xml` & `activity_history.xml`) :** L'interface repose sur des `LinearLayout` imbriqués exploitant l'attribut `layout_weight` pour proposer un design fluide qui s'adapte aux dimensions des terminaux. Textes déportés dans `strings.xml`.
3.  **Contrôleur (`MainActivity.java` & `HistoryActivity.java`) :** Les activités se chargent d'instancier les éléments UI, de brancher les écouteurs d'événements (`setOnClickListener`) sur le modèle et d'orchestrer la navigation et la persistance. Le code des écouteurs est factorisé pour éviter toute redondance.

---

## Compilation et Exécution

L'application a été testée et validée sur l'émulateur Android Studio (Pixel / API 35).

Pour lancer le projet :
1.  Cloner le dépôt localement.
2.  Ouvrir le projet sous **Android Studio**.
3.  Synchroniser Gradle (Build).
4.  Lancer l'application via le bouton **Run 'app'** sur un émulateur ou un téléphone physique Android.

---

## Contenu du dépôt

*   `app/src/main/java/.../` : Code source Java (Modèle & Activités).
*   `app/src/main/res/layout/` : Fichiers XML des vues.
*   `app/src/main/res/values/` : Définition des couleurs, thèmes et ressources textuelles (`strings.xml`).
*   `rapport_be2.pdf` : Compte-rendu du projet incluant les schémas de hiérarchie des vues et l'analyse des difficultés rencontrées lors du développement.