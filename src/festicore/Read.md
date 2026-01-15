# FestiCore - Système de Billetterie de Festival
**Auteurs :** Théo & Geoffrey
**Cours :** Challenge Technique 3A - ESIEA

FestiCore est une application Java permettant la gestion complète d'un festival de musique. 
Elle gère la programmation des concerts, 
les quotas de places et intègre un moteur de **tarification dynamique** 
intelligent pour la vente de billets (Pass, Tickets, Activités).

## Outils Techniques
| Outil | Utilisation                      |
| :--- |:---------------------------------|
| **Java 23** | Langage principal                |
| **Jackson** | Sérialisation & Persistance des données (JSON) |
| **JUnit 5** | Tests Unitaires & d'Intégration  |
| **GitLab** | Gestion de version (CI/CD)       |

## Structure du projet
* `src/festicore/core_create` : Cœur du métier (Festival, Concert, Artist, Stage).
* `src/festicore/offers` : Hiérarchie des offres (Pass, Ticket, ActivityOffer).
* `src/festicore/business_logic` : **Moteur de prix** (Règles dynamiques, Services).
* `src/festicore/users_history` : Gestion des utilisateurs et historique d'actions.
* `src/festicore/ui` : Interface Utilisateur en ligne de commande (CLI).
* `src/festicore/infrastructure` : Gestion technique (JSON, Logs, Exceptions).
* `festicore_data.json` : Base de données persistante.
* `properties.txt` : Configuration de l'application (Niveau de Logs).

## Fonctionnalités principales
* **Moteur de Prix Dynamique** : Algorithme ajustant les prix en temps réel selon 4 règles (Remplissage, Date, Fidélité, VIP).
* **Persistance JSON** : Chargement et sauvegarde automatique de l'état complet (Utilisateurs, Réservations, Concerts).
* **Internationalisation (i18n)** : Adaptation automatique des devises (€, $, £...) et formats de date selon la région ou le choix utilisateur.
* **Gestion des Quotas** : Contrôle strict des capacités par scène et par offre (Pattern Observer/Check).
* **Journalisation (Logs)** : Suivi de l'activité technique configurable via `properties.txt`.

## Guide Complet des Commandes

<details>
  <summary><b>Gestion de Compte</b></summary>

| Commande | Action |
| :--- | :--- |
| `--i` | **Inscription** d'un nouvel utilisateur |
| `--c` | **Connexion** à un compte existant |
| `--a` | Voir mes billets réservés et l'historique |

</details>

<details>
  <summary><b>Festival & Programmation</b></summary>

| Commande | Action |
| :--- | :--- |
| `--p` | **Voir le programme** complet du festival |
| `--r` | Rechercher des concerts par date |

</details>

<details>
  <summary><b>Achat & Billetterie</b></summary>

| Commande | Action |
| :--- | :--- |
| `--b` | **Acheter un billet** (Lance le processus d'achat dynamique) |
| `--devise` | Changer la monnaie d'affichage (EUR, USD, GBP, JPY...) |

</details>

<details>
  <summary><b>Système</b></summary>

| Commande | Action |
| :--- | :--- |
| `exit` | Quitter l'application et sauvegarder les données |

</details>

## Règles de Tarification (Business Logic)
Le prix affiché lors de l'achat (`--b`) est calculé dynamiquement selon :
1.  **Date** : +10% à +30% si l'achat est proche de l'événement (J-20, J-10).
2.  **Stock** : Augmentation si le quota est presque atteint (>75% vendu).
3.  **VIP** : Taxe de prestige pour les accès VIP/Backstage.
4.  **Fidélité** : Un utilisateur fréquent peut voir le prix ajusté.