# Revio

> Application web de suivi d'arbitrage Amazon FBA : de l'achat en magasin à la vente, avec calcul automatique de la rentabilité.

Revio permet de tenir une fiche de suivi complète pour chaque produit acheté. 
On suit un produit depuis son achat jusqu'à sa vente, en enregistrant le magasin, 
le prix d'achat, les frais FBA, le transport, le stockage et la commission Amazon. 
À partir de ces informations, Revio calcule le bénéfice et le rendement, et donne un conseil sur la rentabilité du produit.

## Pourquoi ce projet ?

L'arbitrage Amazon FBA consiste à acheter des produits en magasin moins cher que leur prix sur Amazon, puis à les envoyer dans les entrepôts Amazon, qui s'occupent de la vente et de l'expédition.

L'application Amazon Seller montre ce qui se passe une fois le produit chez Amazon (ventes, stock, frais), mais rien de ce qui se passe avant : le magasin, le prix d'achat, les produits pas encore envoyés, les notes. Beaucoup de revendeurs suivent donc tout ça dans un tableur.

Revio remplace ce tableur et relie l'achat en magasin à la vente sur Amazon, au même endroit.

Ce projet a aussi trois objectifs :
- **Apprendre** en construisant un vrai logiciel, de la conception aux tests.
- **Montrer** un projet concret, de bout en bout.
- **Répondre à un vrai besoin** plutôt qu'à un exercice.

## Fonctionnalités

### V1 (en cours)
- **Ajouter un produit** : nom, code EAN, magasin, date et prix d'achat, prix de vente estimé, frais Amazon, unités achetées, et des notes libres (fin de promo, prix plancher, autorisation de marque…).
- **Scanner le code-barres** avec la caméra du téléphone pour remplir le code EAN.
- **Calcul automatique** du bénéfice par unité et du rendement.
- **Conseil sur la rentabilité**, avec sa raison :
    - perte → *À éviter*
    - bénéfice < 2 € ou rendement < 30 % → *Marge trop faible*
    - rendement ≥ 100 % → *Excellent*
    - sinon → *Intéressant*
- **Suivi du statut** : à envoyer → envoyé → en vente → vendu (ou problème).
- **Liste des produits**, filtrable par statut.
- **Tableau de bord** : argent investi, bénéfice prévu, rendement prévu, bénéfice réalisé, unités achetées et vendues.

### V2 (prévue)
- Connexion à l'API Amazon (SP-API) pour récupérer les prix et les ventes.
- Comptes utilisateurs sécurisés.
- Mise en ligne.
- Enregistrement de chaque vente pour un bénéfice réalisé exact.

## Technologies

| Technologie | Rôle | Pourquoi ce choix |
|---|---|---|
| Java 21 + Spring Boot | Le cœur de l'application |Langage étudié en licence, framework très utilisé en entreprise |
| Thymeleaf | Génère les pages HTML côté serveur | Peu de JavaScript nécessaire |
| CSS maison | Le design, pensé pour mobile | Pas de Bootstrap, pour apprendre et garder la main sur le style |
| JavaScript | Seulement pour le scan du code-barres | La caméra n'est accessible que depuis le navigateur |
| PostgreSQL | Stocke les produits | Base de données libre, gratuite et robuste |
| JUnit | Tests des calculs | Vérifier que bénéfice, rendement et conseil sont justes |
| Maven + Git/GitHub | Build et versionnement | Outils standards |

## Choix de conception

- **Application web plutôt que mobile** : elle fonctionne sur tous les téléphones, iPhone comme Android, sans rien installer.
- **Architecture en 3 couches** (Controller, Service, Repository) : chaque couche a un seul rôle, et les calculs sont isolés dans le Service, donc faciles à tester.
- **`BigDecimal` pour l'argent** : `double` fait des erreurs d'arrondi (0.1 + 0.2 ≠ 0.3), inacceptables pour des prix.
- **Sécurité dès la conception** : pas de setter pour l'identifiant, mot de passe de la base hors du code (variable d'environnement), utilisateur PostgreSQL aux droits limités, et contraintes `CHECK` dans la base (prix d'achat > 0, code EAN de 8 ou 13 chiffres, statut autorisé…) qui refusent une donnée invalide même si le code la laisse passer. La validation des saisies du formulaire arrive à l'étape suivante.
- **Un conseil qui s'explique** : Revio ne dit pas seulement « à éviter », il dit pourquoi.

## Avancement

- [x] Projet Spring Boot créé et versionné
- [x] Conception : architecture, classe Produit, table, maquettes des écrans
- [x] Calculs (bénéfice, rendement, conseil) testés avec JUnit
- [x] Base de données PostgreSQL
- [ ] Formulaire d'ajout d'un produit
- [ ] Liste des produits et suivi du statut
- [ ] Design mobile
- [ ] Tableau de bord
- [ ] Scan du code-barres

## Lancer le projet

Prérequis : Java 21 et PostgreSQL.

**1. Créer la base** (dans psql, avec le super-utilisateur `postgres`) :

```sql
CREATE USER arbitrage_app WITH PASSWORD 'choisir_un_mot_de_passe';
CREATE DATABASE arbitrage OWNER arbitrage_app;
```

La table est créée automatiquement au démarrage (`src/main/resources/schema.sql`).

**2. Donner les identifiants en variables d'environnement** (jamais dans le code) :

```powershell
$env:DB_USERNAME="arbitrage_app"
$env:DB_PASSWORD="votre_mot_de_passe"
```

Sous Linux/macOS : `export DB_USERNAME=arbitrage_app` et `export DB_PASSWORD=votre_mot_de_passe`.

**3. Lancer :**

```bash
./mvnw test             (lancer les tests)
./mvnw spring-boot:run  (démarrer l'application)
```

Sous Windows, remplacer **./mvnw** par **.\mvnw**.

## Auteur 

Projet réalisé par :

BOUTERFA Mohammed diplômé d'une licence informatique à CY Cergy Paris Université 
