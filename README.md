# Convertisseur – LAB 5

Application Android permettant de réaliser un convertisseur de température et de distance à l’aide des fragments et des onglets.

## Objectif:
Le but de ce laboratoire est de :
- Comprendre l’utilisation des fragments avec ViewPager2
- Créer une navigation par onglets avec TabLayout
- Réaliser des conversions simples
- Gérer les interactions utilisateur
- Ajouter un menu “Quitter”
- Intercepter la touche Retour avec une boîte de confirmation

## Description de l’application:
L’application contient :
- Une interface principale moderne
- Une barre d’onglets
- Deux fragments :
    - Fragment Température
    - Fragment Distance
- Un menu permettant de quitter l’application
- Une boîte de dialogue de confirmation avant fermeture

## Fonctionnalités:
- Navigation entre deux onglets
- Conversion Celsius ↔ Fahrenheit
- Conversion Kilomètres ↔ Miles
- Saisie d’une valeur numérique
- Affichage du résultat avec deux chiffres après la virgule
- Message Toast si le champ est vide
- Confirmation avant de quitter l’application

## Technologies utilisées:
- Android Studio
- Java
- XML
- Material Components
- ViewPager2
- API minimum : 24 (Android 7.0)

## Aperçu de l’application:

<p align="center">
  <img width="244" src="https://github.com/user-attachments/assets/b84e0e74-2677-4fd7-8371-55fd6ff73755" />
  <img width="244" src="https://github.com/user-attachments/assets/0f993cb5-de3d-46df-8484-65154444ab50" />
</p>

<p align="center">
  <img width="244" src="https://github.com/user-attachments/assets/ce5207ac-15e0-46ad-9e2c-f8f7af85a388" />
  <img width="244" src="https://github.com/user-attachments/assets/3baa6816-5c50-4799-99ef-504c3ed9230f" />
  <img width="244" src="https://github.com/user-attachments/assets/310c3d5c-ffb2-47ed-86e5-6d1e47141916" />
</p>


## Structure du projet:

### **res/layout/activity_main.xml** – Interface principale

Ce fichier représente la structure globale de l’application.

- Structure générale:
   - Un LinearLayout vertical
   - Un titre principal
   - Une barre d’onglets
   - Un ViewPager2 pour afficher les fragments

- Barre d’onglets:
   - TabLayout
   - Permet de choisir entre Température et Distance

- Zone dynamique:
   - ViewPager2
   - Affiche le fragment correspondant à l’onglet sélectionné

### **res/layout/fragment_temp.xml** – Fragment Température

- Contenu:
  - Titre du convertisseur
  - Deux RadioButton
  - Champ de saisie
  - Bouton de conversion
  - Zone de résultat

- Fonction:
  - Convertit Celsius vers Fahrenheit
  - Convertit Fahrenheit vers Celsius
  - Affiche le résultat formaté

### **res/layout/fragment_distance.xml** – Fragment Distance

- Contenu:
  - Titre du convertisseur
  - Deux RadioButton
  - Champ de saisie
  - Bouton de conversion
  - Zone de résultat

- Fonction:
  - Convertit Kilomètres vers Miles
  - Convertit Miles vers Kilomètres
  - Affiche le résultat formaté

### **res/drawable/** – Design personnalisé

Les fichiers drawable définissent l’apparence graphique de l’application.

- **bg_app_gradient.xml**:

      -- Fond global avec dégradé coloré
      -- Donne un aspect moderne et dynamique

- **bg_card_converter.xml**:

      -- Carte blanche principale
      -- Coins arrondis
      -- Contient les éléments du fragment

- **bg_button_gradient.xml**:

      -- Bouton principal avec dégradé violet / rose
      -- Utilisé pour les boutons de conversion

- **bg_result_box.xml**:

      -- Zone stylisée pour afficher le résultat
      -- Fond doux avec bordure légère

### **res/values/** – Ressources globales

- **colors.xml**:

      -- Centralise les couleurs de l’application
      -- Facilite la modification du design
      -- Assure une cohérence visuelle

- **themes.xml / themes-night.xml**:

      -- Définit le thème global
      -- Personnalise l’apparence de l’application
      -- Évite l’apparence Android par défaut

### **java/com/example/converttabsjava/MainActivity.java** – Activité principale

- **Initialisation**:

      -- Charge activity_main.xml
      -- Initialise TabLayout et ViewPager2

- **Navigation**:

      -- Utilise TabLayoutMediator
      -- Synchronise les onglets avec les fragments

- **Menu**:

      -- Ajoute l’option “Quitter”
      -- Affiche une boîte de dialogue de confirmation

- **Retour arrière**:

      -- Intercepte la touche Retour
      -- Demande confirmation avant de fermer l’application

### **java/com/example/converttabsjava/ConverterPagerAdapter.java**

- **Fonction**:

      -- Fournit les fragments au ViewPager2
      -- Associe chaque position à un fragment

- **Méthodes clés**:

      -- createFragment() → retourne le fragment correspondant
      -- getItemCount() → indique le nombre d’onglets

### **java/com/example/converttabsjava/TemperaturePanelFragment.java**

- **Fonction**:

      -- Gère la conversion de température
      -- Lit la valeur saisie
      -- Vérifie si le champ est vide
      -- Affiche le résultat

- **Conversions utilisées**:

      -- Celsius vers Fahrenheit : valeur × 9 / 5 + 32
      -- Fahrenheit vers Celsius : (valeur - 32) × 5 / 9

### **java/com/example/converttabsjava/DistancePanelFragment.java**

- **Fonction**:

      -- Gère la conversion de distance
      -- Lit la valeur saisie
      -- Vérifie si le champ est vide
      -- Affiche le résultat

- **Conversions utilisées**:

      -- Kilomètres vers Miles : valeur × 0.621371
      -- Miles vers Kilomètres : valeur / 0.621371

## Conclusion:
Ce laboratoire permet de créer une application Android plus moderne en utilisant :
   - une navigation par onglets
   - des fragments indépendants
   - ViewPager2 pour gérer les pages
   - TabLayout pour l’interface de navigation
   - AlertDialog pour confirmer la fermeture
   - des ressources XML pour personnaliser le design

Il constitue une bonne introduction aux applications Android modulaires avec plusieurs écrans et une interface visuelle plus professionnelle.
