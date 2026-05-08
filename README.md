# TaskFlow – WellBeing

> Application de gestion d'habitudes collaboratives  
> Module : Conception Logicielle | 2025-2026 | Pr. LABBIHI

---

## 👥 Équipe

| Nom                   | Rôle                 |
|-----------------------|----------------------|
| Mohamed ayoub souihal | Models  |
| Achraf satih          | Services             |
| Zahra Marzoug         | Design Patterns      |
| Elorf ibrahim         | Diagrammes UML       |

---

## 📋 Description

TaskFlow est une application collaborative de gestion  
d'habitudes personnelles (Well-Being).  
Elle permet à plusieurs utilisateurs de créer, organiser  
et suivre leurs habitudes au sein d'un programme.

### Fonctionnalités principales
- Gestion des utilisateurs (inscription, connexion, rôles)
- Gestion des programmes (créer, modifier, membres)
- Gestion des habitudes (créer, assigner, changer état)
- Notifications automatiques (pattern Observer)
- Recherche et filtrage des habitudes

---

## 🏗️ Structure du projet
''' ## 🏗️ Structure du projet

```
TaskFlow-WellBeing/
├── docs/
│   └── diagrammes/
│       ├── use_case.png
│       ├── class_diagram.png
│       ├── sequence_creer_habitude.png
│       ├── sequence_notification.png
│       ├── activite_cycle_habitude.png
│       └── activite_connexion.png
│
├── src/
│   ├── main/java/
│   │   ├── models/
│   │   │   ├── IUtilisateur.java
│   │   │   ├── Role.java
│   │   │   ├── EtatHabitude.java
│   │   │   ├── HabitType.java
│   │   │   ├── Profil.java
│   │   │   ├── Utilisateur.java
│   │   │   ├── Administrateur.java
│   │   │   ├── Habitude.java
│   │   │   ├── Note.java
│   │   │   ├── Tache.java
│   │   │   ├── Programme.java
│   │   │   ├── Participation.java
│   │   │   ├── Notification.java
│   │   │   └── Systeme.java
│   │   │
│   │   ├── services/
│   │   │   ├── UtilisateurService.java
│   │   │   ├── HabitudeService.java
│   │   │   └── ProgrammeService.java
│   │   │
│   │   ├── patterns/
│   │   │   ├── observer/
│   │   │   │   ├── Observer.java
│   │   │   │   ├── Observable.java
│   │   │   │   └── NotificationService.java
│   │   │   ├── factory/
│   │   │   │   └── HabitFactory.java
│   │   │   └── singleton/
│   │   │       └── AppConfig.java
│   │   │
│   │   └── utils/
│   │       ├── DateUtils.java
│   │       └── FilterUtils.java
│   │
│   └── test/
│       └── MainTest.java
│
├── javadoc/
│   └── index.html
│
├── swagger.yaml
├── README.md
└── .gitignore
```

'''








## 🧩 Design Patterns

### Observer — Notifications automatiques
Utilisateur implements Observer
NotificationService implements Observable
→ Lorsqu'une habitude est assignée,
tous les membres abonnés reçoivent
une notification automatiquement.

### Factory — Création d'habitudes
HabitFactory.create(HabitType.SPORT, "Marche 30min", date)
→ Centralise la création des habitudes.
Génère automatiquement id et description
selon le type.

### Singleton — Configuration globale
AppConfig.getInstance()
→ Une seule instance de configuration
dans toute l'application.
Utilisée pour dbUrl, maxMembres, version.


---

## 📊 Diagrammes UML

| Diagramme | Fichier |
|-----------|---------|
| Cas d'utilisation | `docs/diagrammes/use_case.png` |
| Classes | `docs/diagrammes/class_diagram.png` |
| Séquence — Créer habitude | `docs/diagrammes/sequence_creer_habitude.png` |
| Séquence — Notification | `docs/diagrammes/sequence_notification.png` |
| Activité — Cycle habitude | `docs/diagrammes/activite_cycle_habitude.png` |
| Activité — Connexion | `docs/diagrammes/activite_connexion.png` |

---

## ▶️ Lancer le projet

### Compiler
```bash
cd src/main/java
javac -d out models/*.java patterns/observer/*.java patterns/factory/*.java patterns/singleton/*.java services/*.java utils/*.java Main.java
```

### Exécuter
```bash
java -cp out Main
```

### Générer la Javadoc
```bash
javadoc -protected -splitindex -use -author -version \
  -d javadoc \
  -sourcepath src/main/java \
  -subpackages models:services:patterns:utils
```

---

## 🔌 API — Swagger

La documentation de l'API est disponible dans `swagger.yaml`.

### Endpoints principaux

| Méthode | Endpoint | Description |
|---------|----------|-------------|
| POST | `/auth/login` | Connexion utilisateur |
| GET | `/utilisateurs` | Liste des utilisateurs |
| POST | `/utilisateurs` | Créer un utilisateur |
| POST | `/programmes` | Créer un programme |
| POST | `/programmes/{id}/membres` | Ajouter un membre |
| POST | `/habitudes` | Créer une habitude |
| PUT | `/habitudes/{id}/etat` | Changer l'état |
| PUT | `/habitudes/{id}/assigner` | Assigner à un membre |
| GET | `/notifications` | Liste des notifications |

### Visualiser le Swagger
Ouvrir https://editor.swagger.io
Coller le contenu de swagger.yaml
Visualiser l'API

---

## 🛠️ Technologies

| Technologie | Usage |
|-------------|-------|
| Java 11+ | Langage principal |
| Javadoc | Documentation technique |
| Swagger 3.0 | Documentation API |
| Git / GitHub | Versionnement |
| IntelliJ IDEA | IDE |

---

##  Principes appliqués

- ✅ **SOLID** — Single Responsibility, Open/Closed...
- ✅ **KISS** — Keep It Simple
- ✅ **Design Patterns** — Observer, Factory, Singleton
- ✅ **UML** — Use Case, Classes, Séquence, Activité
- ✅ **Javadoc** — Documentation de chaque classe
- ✅ **Swagger** — Documentation de l'API

---

## 📁 Git — Branches





### Convention des commits
```bash
feat: add Utilisateur model
feat: add HabitudeService
fix: correct Observer pattern
docs: add class diagram
refactor: clean Administrateur
```

---



## 📄 Licence

Projet académique — École Supérieure de Technologie  
Module Conception Logicielle 2025-2026