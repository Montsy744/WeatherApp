# Weather-Sport

## 📋 Description

**Weather-Sport** est une application web permettant de répertorier des licences sportives et de les filtrer en fonction des conditions météorologiques. Par exemple, l'utilisateur peut consulter la liste des sports praticables sous la pluie, par fort vent, ou encore par forte chaleur.

L'objectif est de croiser des données météo en temps réel avec une base de référence de sports/licences, afin de proposer une recommandation adaptée aux conditions du moment.

## 🛠️ Stack technique

- **Backend** : Spring Boot (Java)
- **Frontend** : Vue.js
- **Base de données** : PostgreSQL
- **Conteneurisation** : Docker / Docker Compose
- **CI/CD** : GitLab CI

## 📁 Structure du projet

```
WeatherApp/
├── back-end/          # API Spring Boot
├── front-end/         # Application Vue.js
├── docker-compose.yml # Orchestration des services
├── .gitlab-ci.yml     # Pipeline CI/CD
└── README.md
```

## 🚀 Lancer le projet

### Prérequis

- Docker
- Docker Compose

### Installation

1. Cloner le dépôt :
   ```bash
   git clone https://github.com/Montsy744/WeatherApp.git
   cd WeatherApp
   ```

2. Lancer l'application avec Docker Compose :
   ```bash
   docker compose up --build
   ```

3. Accéder à l'application :
   - **Frontend** : http://localhost:PORT
   - **Backend (API)** : http://localhost:PORT/api

> ⚠️ Adapter les ports ci-dessus selon la configuration définie dans `docker-compose.yml`.

## ✨ Fonctionnalités

- Consultation d'une liste de licences sportives
- Filtrage des sports en fonction de la météo (pluie, vent, chaleur, etc.)
- Récupération des données météo via une API externe
- Interface utilisateur réactive développée en Vue.js

## 👤 Auteur

Projet réalisé dans le cadre de la formation **Nextoo Academy**.
