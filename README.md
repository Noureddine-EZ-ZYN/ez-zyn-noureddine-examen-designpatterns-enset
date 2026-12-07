
# Gestion des expéditions

Application Java de gestion des expéditions de colis entre différents sites logistiques. Le projet met en pratique plusieurs Design Patterns ainsi que la programmation orientée aspect (AOP), avec une interface graphique développée en JavaFX.

## Fonctionnalités

- Gestion des colis : référence et poids.
- Gestion des sites et des tronçons.
- Création d'itinéraires composés de plusieurs tronçons.
- Calcul automatique du coût des expéditions.
- Choix entre tarification standard et express.
- Ajout d'options supplémentaires aux tronçons.
- Gestion du cycle de vie d'une expédition.
- Notification automatique des observateurs.
- Journalisation des opérations.
- Contrôle d'accès selon le rôle de l'utilisateur.
- Interface graphique JavaFX.

## Technologies utilisées

| Technologie | Utilisation |
|---|---|
| Java | Langage de programmation |
| Maven | Gestion des dépendances et construction |
| JavaFX | Interface graphique |
| AspectJ | Programmation orientée aspect |
| UML | Modélisation du système |

## Design Patterns implémentés

### 1. Strategy Pattern
Encapsulation des politiques tarifaires :
- `TarifStandard`
- `TarifExpress`

### 2. Adapter Pattern
Adaptation d'un ancien calculateur tarifaire afin de le rendre compatible avec l'interface `PolitiqueTarifaire`.

### 3. Decorator Pattern
Ajout dynamique et cumulable d'options aux tronçons :
- `SuiviRenforce` : +3 DH.
- `ManutentionSpeciale` : +7 DH.

### 4. State Pattern
Gestion des états d'une expédition :
- `Preparation`
- `EnTransit`
- `Livree`

Les transitions sont contrôlées afin d'empêcher les opérations non autorisées.

### 5. Observer Pattern
Notification automatique des observateurs après chaque changement réussi de l'état de l'expédition.

### 6. Aspect-Oriented Programming (AOP)

**Logging Aspect :**
- Journalisation des appels aux méthodes du modèle.
- Identification des opérations réussies.
- Journalisation des exceptions.

**Security Aspect :**
- Contrôle des accès aux opérations sensibles.
- Seul un utilisateur ayant le rôle `AGENT` peut expédier un colis ou confirmer sa livraison.

## Architecture du projet

```text
gestion-expeditions/
│
├── src/
│   ├── main/
│   │   └── java/
│   │       └── net/
│   │           └── noureddine/
│   │               │
│   │               ├── Main.java
│   │               ├── MainFX.java
│   │               │
│   │               ├── model/
│   │               ├── strategy/
│   │               ├── adapter/
│   │               ├── decorator/
│   │               ├── state/
│   │               ├── observer/
│   │               └── aspect/
│   │
│   └── test/
│
├── pom.xml
└── README.md
```

## Règles de tarification

### Tarif standard

```text
Coût = 5 + (0.08 × distance) + (1.50 × poids)
```

### Tarif express

```text
Coût = 10 + (0.12 × distance) + (2 × poids)
```

Les options supplémentaires sont cumulables :
- Suivi renforcé : 3 DH.
- Manutention spéciale : 7 DH.

## Exemple d'utilisation

Une expédition contient un colis de référence `C001`, pesant 10 kg, avec deux tronçons :

| Tronçon | Itinéraire | Distance | Tarif | Options |
|---|---|---:|---|---|
| 1 | Casablanca → Rabat | 100 km | Standard | Suivi renforcé |
| 2 | Rabat → Fès | 200 km | Express | Suivi + Manutention |

### Résultat du calcul

| Désignation | Montant |
|---|---:|
| Tronçon 1 | 28 + 3 = 31 DH |
| Tronçon 2 | 54 + 3 + 7 = 64 DH |
| **Total** | **95 DH** |

## Cycle de vie d'une expédition

```text
       PREPARATION
            |
            | expedier()
            | (rôle AGENT)
            v
        EN TRANSIT
            |
            | confirmerLivraison()
            | (rôle AGENT)
            v
          LIVREE
```

Les modifications de l'itinéraire sont autorisées uniquement pendant l'état `PREPARATION`.

## Installation et exécution

### Prérequis

- JDK 17 ou version compatible.
- Apache Maven.
- IntelliJ IDEA ou un autre IDE Java.
- JavaFX 21.0.2.

### 1. Cloner le projet

```bash
git clone <URL_DU_DEPOT>
cd gestion-expeditions
```

### 2. Compiler le projet

```bash
mvn clean compile
```

### 3. Lancer l'application console

```bash
mvn exec:java
```

Cette commande nécessite une configuration du plugin Maven Exec dans le `pom.xml`, si elle n'est pas déjà présente.

### 4. Lancer l'interface graphique JavaFX

```bash
mvn clean javafx:run
```

## Scénarios de test

1. Créer un colis.
2. Ajouter les tronçons de son itinéraire.
3. Choisir les politiques tarifaires.
4. Ajouter les options supplémentaires.
5. Calculer le coût total.
6. Tester le refus d'expédition avec le rôle `CLIENT`.
7. Tester l'expédition avec le rôle `AGENT`.
8. Confirmer la livraison avec le rôle `AGENT`.
9. Vérifier les notifications des observateurs et les journaux générés par Logging Aspect.

## Auteur

**Noureddine EZ-ZYN**

Étudiant ingénieur en Génie Logiciel et Systèmes Informatiques Distribués.

ENSET Mohammedia

---

**Projet académique — Examen de Design Patterns, Décembre 2026.**
