# I. Cœur de Système et Gestion des Utilisateurs

## T01 : Inscription standard (Happy Path) — 2 pts

**Fonctionnalité :**
Création de compte utilisateur (--c).

**Objectif :**
Vérifier qu'un visiteur peut s'inscrire et que ses données sont persistées en mémoire pour une utilisation immédiate.

**Scénario :**
Inscription d'un nouvel utilisateur valide.

### Conditions initiales
- L'application est lancée.
- L'email "alice@test.com" n'existe pas encore dans le système.

### Étapes du test
1. Saisie de la commande : --c.
2. Saisie des données : Nom="Alice", Email="alice@test.com", Tél="0600000000".
3. Validation du formulaire.

### Résultats attendus
- Un objet User est instancié et ajouté à la collection users.
- Un message de confirmation s'affiche.
- L'utilisateur peut immédiatement se connecter via la commande --i.

## T02 : Sécurité et Authentification — 2 pts

**Fonctionnalité :**  
Connexion utilisateur (--i).

**Objectif :**  
Garantir la sécurité des accès en rejetant les identifiants invalides.

**Scénario :**  
Tentative de connexion avec un mauvais mot de passe.

### Conditions initiales
- L'utilisateur "alice@test.com" existe.

### Étapes du test
1. Saisie de la commande : --i.
2. Saisie : Email="alice@test.com", MotDePasse="mauvaisPassword".

### Résultats attendus
- Le système lève et attrape une AuthenticationException (ou équivalent).
- Un message d'erreur explicite est affiché sur la console.
- L'accès au menu "Utilisateur connecté" est refusé.

---

# II. Consultation et Achat

## T03 : Recherche Multicritères — 3 pts

**Fonctionnalité :**  
Consultation de la programmation (-r).

**Objectif :**  
Valider la composition des objets (Lien Concert -> Artiste -> Scène) et le filtrage.

**Scénario :**  
Recherche filtrée par date et scène.

### Conditions initiales
- Le festival contient des données chargées (Concerts, Scènes).

### Étapes du test
1. Saisie de la commande : -r.
2. Saisie des critères : Date="15/07/2025", Scène="Main Stage".

### Résultats attendus
- Le système affiche uniquement les concerts correspondants.
- Chaque entrée affiche correctement le nom de l'Artiste et le nom de la Scène (preuve que les relations entre objets sont correctes).

---

## T04.1 : Achat Standard et historique — 3 pts

**Fonctionnalité :**  
Achat de réservation (-b).

**Objectif :**  
Vérifier le cycle complet d'un achat : sélection, paiement simulé, création de réservation.

**Scénario :**  
Achat d'un "Pass 1 Jour" par un utilisateur connecté.

### Conditions initiales
- L'utilisateur "Alice" est connecté.
- L'offre "Pass 1 Jour" a un stock > 0.

### Étapes du test
1. Saisie de la commande : -b.
2. Sélection de l'offre "Pass 1 Jour".
3. Saisie des infos CB fictives "1234-5678...".

### Résultats attendus
- Une Reservation est créée et liée à l'utilisateur "Alice".
- Le solde (si simulé) est débité.
- Le quota de l'offre diminue de 1.
- La réservation apparaît dans l'historique (-a). (peut être le couper en 2)

---

## T04.2 : Achat Standard et historique — 3 pts

---

## T05 : Gestion des Quotas — 1 pt

**Fonctionnalité :**  
Contrôle de capacité.

**Objectif :**  
Garantir qu'aucun billet n'est vendu au-delà de la capacité maximale définie.

**Scénario :**  
Tentative d'achat de la 101ème place.

### Conditions initiales
- L'activité "MeetGreet_01" est limitée à 100 places.
- placesRestantes = 0.

### Étapes du test
1. Tentative d'achat pour "MeetGreet_01".

### Résultats attendus
- Le système lève une CapacityExceededException (ou SoldOutException).
- L'achat est bloqué.
- Le compteur de places restantes reste à 0 (pas de valeur négative).

---

# III. Aspects Techniques et Persistance

## T06 : Persistance JSON — 4 pts

**Fonctionnalité :**  
Sauvegarde et Chargement des données.

**Objectif :**  
Assurer la pérennité des données entre deux exécutions du programme.

**Scénario :**  
Redémarrage de l'application après un achat.

### Conditions initiales
- Une réservation ID "RES-123" a été effectuée.
- Le fichier festival_data.json existe.

### Étapes du test
1. Fermeture de l'application.
2. Relance de l'application.
3. Connexion de l'utilisateur et consultation de l'historique (-a).

### Résultats attendus
- La réservation "RES-123" est présente dans la liste.
- Les détails (Prix, Date) sont identiques à ceux enregistrés avant la fermeture.

---

## T07 : Qualité - Journalisation — 5 pts

**Fonctionnalité :**  
Système de Logs configurable.

**Objectif :**  
Vérifier que le niveau de log est contrôlé par le fichier .properties.

**Scénario :**  
Filtrage des logs par niveau.

### Conditions initiales
- Fichier config.properties : log.level=WARNING.

### Étapes du test
1. L'application exécute une action de niveau INFO (ex: "L'utilisateur consulte le menu").
2. L'application exécute une action de niveau WARNING (ex: "Tentative de connexion échouée").

### Résultats attendus
- Le fichier de log contient uniquement le message WARNING.
- Le message INFO est ignoré.

---

# IV. Défis Techniques (Bonus)

## T08 : Tarification Dynamique (Défi 1)

**Fonctionnalité :**  
Calcul du prix en temps réel.

**Objectif :**  
Prouver que l'algorithme augmente le prix en cas de forte affluence.

**Scénario :**  
Comparaison de prix selon le remplissage.

### Conditions initiales
- Offre A : Remplissage 10% (Prix de base 50€).
- Offre B : Remplissage 95% (Prix de base 50€).

### Étapes du test
1. Appel de PricingService.computePrice(offer,A context).
2. Appel de PricingService.computePrice(offerB, context).

### Résultats attendus
- Prix calculé pour B > Prix calculé pour A.
- Exemple attendu : B = 60€ (majoration +20%), A = 50€.

---

## T09 : Remboursement Partiel (Défi 2)

**Fonctionnalité :**  
Annulation de réservation.

**Objectif :**  
Valider la logique métier complexe du remboursement partiel.

**Scénario :**  
Annulation tardive (J-1).

### Conditions initiales
- Réservation VIP active (Valeur 1000€).
- Date actuelle = Date événement - 1 jour.

### Étapes du test
1. Appel de la méthode d'annulation sur la réservation.

### Résultats attendus
- Le statut de la réservation passe à REFUNDED (ou CANCELED).
- Le montant remboursé est calculé à 50% (500€) selon la règle métier.
- Le quota de l'événement est incrémenté de +1.

---

## T10 : Recherche Historique et Polymorphisme (Défi 3)

**Fonctionnalité :**  
Historique d'activité avancée.

**Objectif :**  
Vérifier le traitement polymorphique des événements (Achats, Connexions, Annulations).

**Scénario :**  
Recherche d'une action spécifique via UUID .

### Conditions initiales
- L'historique contient des objets hétérogènes (PurchaseEvent, LoginEvent, CancellationEvent) héritant tous de AbstractEvent.

### Étapes du test
1. Recherche dans la liste via l'ID unique d'un événement.

### Résultats attendus
- Le système retourne l'obj
  et correct.
- L'affichage des détails utilise la méthode toString() ou display() spécifique à la sous-classe (Preuve du polymorphisme).

---

## T11 : Internationalisation (Défi 5)

**Fonctionnalité :**  
Adaptation Locale (FR/US).

**Objectif :**  
Vérifier l'affichage correct des devises et dates selon la configuration système.

**Scénario :**  
Changement de région.

### Conditions initiales
- Objet Billet avec prix = 150.0 et date = 15 juillet 2025.

### Étapes du test
1. Configurer Locale.getDefault() sur Locale.US.
2. Afficher le billet.

### Résultats attendus
- Prix affiché : "$174.93" (vs "150,00 €"). (apparemment complexe)
- Date affichée : "07/15/2025" (vs "15/07/2025").
