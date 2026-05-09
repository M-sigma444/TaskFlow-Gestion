# TaskFlow 

> Application de gestion d'habitudes collaboratives  
> Module : Conception Logicielle | 2025-2026 | Pr. LABBIHI

---

## 👥 Équipe

| Nom                   | Rôle            |
|-----------------------|-----------------|
| Mohamed ayoub souihal | Models          |
| Achraf satih          | Services        |
| Zahra Marzoug         | Design Patterns |
| Elorf ibrahim         | Diagrammes UML  | 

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

```
TaskFlow /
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



---

## 🔌 API — Swagger

La documentation de l'API est disponible dans `swagger.yaml`.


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


## Historique des commits git 



| Hash      | Auteur        | Date       | Type  | Message                                                 |
|-----------|---------------|------------|-------|---------------------------------------------------------|
| `04547b5` | Mohamed       | 2026-05-09 | other | rm folder                                            |
| `f161218` | achraf4t      | 2026-05-08 | docs  | modifier doc/diagrammes/...                             |
| `f0d35b2` | Mohamed       | 2026-05-08 | docs  | modification de diagramme usecase & class               |
| `50c79cc` | Mohamed       | 2026-05-08 | docs  | add all files of javadoc                                |
| `3492914` | Mohamed       | 2026-05-08 | docs  | Add javadoc                                             |
| `c69a4ae` | Mohamed       | 2026-05-08 | feat  | add implementation MainTest, testPatterns, testServices |
| `3e8c62f` | zahra marzoug | 2026-05-08 | feat  | design pattern factory                                  |
| `a355f4c` | Mohamed       | 2026-05-08 | docs  | Update README.md                                        |
| `ab50664` | Mohamed       | 2026-05-08 | docs  | Update README.md                                        |
| `fb0ac2e` | Mohamed       | 2026-05-08 | docs  | Add first version of swagger.yaml                       |
| `cb32f5b` | Mohamed       | 2026-05-08 | docs  | Add first version of README.md                          |
| `1c394c7` | Mohamed       | 2026-05-08 | other | delete files javadoc                                    |
| `fa13be1` | Mohamed       | 2026-05-08 | feat  | add implementation testModels.java                      |
| `e66d5f6` | Mohamed       | 2026-05-08 | feat  | add implementation patterns observer                    |
| `8a27add` | achraf4t      | 2026-05-08 | other | supprimer .gitkeep                                      |
| `ab23a72` | achraf4t      | 2026-05-08 | other | Merge branch main                                       |
| `c3f8f54` | achraf4t      | 2026-05-08 | feat  | ajoute appConfig                                        |
| `632655c` | zahra marzoug | 2026-05-07 | other | supprimer gitkeep                                       |
| `989b86a` | zahra marzoug | 2026-05-07 | feat  | ajout FilterUtils.java                                  |
| `99cc3e6` | zahra marzoug | 2026-05-07 | feat  | ajout DateUtils.java                                    |
| `7c20ad4` | Mohamed       | 2026-05-07 | feat  | Add second version folder models                        |
| `a3c0a0a` | achraf4t      | 2026-05-07 | other | . ⚠️                                                    |
| `a5ade3f` | achraf4t      | 2026-05-07 | other | supprimer la dernière version                           |
| `be698e6` | achraf4t      | 2026-05-07 | feat  | ajoute des classes services                             |
| `b6ba2ed` | Mohamed       | 2026-05-07 | feat  | add files javadoc                                       |
| `1e4356d` | zahra marzoug | 2026-05-03 | docs  | Ajout diagramme activité                                |
| `31ce73e` | zahra marzoug | 2026-05-03 | docs  | ajout diagramme séquence utilisateur                    |
| `1f53f7b` | zahra marzoug | 2026-05-03 | docs  | ajout diagramme séquence admin                          |
| `50525d4` | Mohamed       | 2026-05-01 | fix   | fix: resolve gitignore conflict                         |
| `612757b` | Mohamed       | 2026-05-01 | feat  | feat: initial project structure                         |
| `483a823` | MohamedAyoub  | 2026-05-01 | feat  | Initial commit                                          |


## 📄 Licence

Projet académique — École Supérieure de Technologie  
Module Conception Logicielle 2025-2026