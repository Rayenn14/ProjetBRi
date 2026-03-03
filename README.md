# 🚀 Projet BRi - Plateforme Dynamique de Services

BRi (Shared Repository of Information) est une plateforme d'échange client-serveur permettant à des programmeurs de mettre à disposition différents services et à des amateurs de s'y connecter pour les utiliser.

## 🧐 Présentation
L'application repose sur un écosystème où les services sont gérés de manière flexible : 
* **Accès Programmeur** : Les programmeurs sont authentifiés par login et mot de passe. Ils déposent, modifient ou suppriment leurs services depuis leur propre serveur FTP.
* **Accès Amateur** : Les amateurs sont en accès libre et peuvent utiliser les services disponibles sans identification préalable.

## 🛠 Fonctionnalités Clés
* **Architecture Multi-Port** : Utilisation de sockets sur deux ports distincts : le port 3000 pour les amateurs et le port 4000 pour les programmeurs.
* **Chargement Dynamique** : Les classes de services sont ajoutées et chargées dynamiquement lors de l'exécution.
* **Norme de Développement** : Pour être intégrée, une classe doit respecter la "norme Bri" et être placée dans un package au nom du login du programmeur.
* **Menu de Gestion** : Les programmeurs disposent d'interfaces pour ajouter, mettre à jour, désinstaller un service ou modifier l'adresse du serveur FTP.

## 💻 Services Développés
Plusieurs services de manipulation de chaînes de caractères ont été conçus pour tester la plateforme :
* **Inversion de texte** : Inverse une chaîne de caractères.
* **Formatage** : Passage d'un texte en majuscules ou minuscules.
* **Analyse de texte** : Comptage du nombre de mots dans une phrase.
* **Vérification de Palindrome** : Détermine si un mot est un palindrome.

## 🚀 Utilisation (Exemples)

### Côté Amateur
Le client se connecte et choisit une activité parmi celles présentes :
1) Inversion de texte
2) Mise en majuscules
3) Comptage de mots

### Côté Programmeur
Le programmeur s'identifie pour accéder à ses outils de gestion :
1) Ajouter un service
2) Mettre à jour un service
3) Modifier l'adresse FTP
4) Désinstaller un service

## 📈 Évolutions et Marges de Progression
* **Gestion des comptes** : Mettre en place un système d'inscription pour les programmeurs et les amateurs.
* **Contrôle des services** : Permettre de suspendre et reprendre un service sans le désinstaller.
* **Interface** : Migration vers une application Web avec une interface graphique pour faciliter la saisie des commandes.

---
*Projet réalisé par Rayen Bouzidi dans le cadre du BUT Informatique.*
