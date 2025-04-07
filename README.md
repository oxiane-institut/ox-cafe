# OX-Cafe

## Description
Création et Administration de Formation Environments (CAFE)

Ox-Cafe sert comme interface utilisateur pour le stack Coder qui crée les environments de formations depuis template (vms, serveurs git, keycloak, configurations reseau, etc)

OxForm via Coder fonctionne bien mais n'est pas assez user-friendly. Donc Ox-CAFE va permettre d'avoir une interface qui communique avec l'API de OxForm.

Pour plus d'informations sur OxForm : (TODO: lien vers oxform)

## Getting started
La collection Postman pour le Coder API dans notre but de créer des workspaces: [ICI](ox-cafe-doc/CoderAPI/General Tests.postman_collection.json)

## Visuals
![High-level architecture Ox-CAFE along with OxForm](ox-cafe-doc/Images/OxCafeArchiHighLevel.png)

Les maquettes de l'UX pour Ox-CAFE se trouve dans [ce pdf](ox-cafe-doc/Documentation/OX Cafe.pdf)

## Installation et Deploiement
(TODO: comment deployer Ox-CAFE)

## Usage
### Création d'une nouvelle session de formation depuis une template
Un formateur doit avoir la possibilité de lancer une session pour son cours

### Addition d'un nouvelle stagaire (et donc nouvelle VM) dans une session existant

## Architectual Components
1. Front (Angular)
2. Back (Spring Boot)
3. Ox-CAFE DB (postgres)
4. Brique pour environment (terraform, init-script?)

## Support

## Roadmap
1. Test des APIs coder avec Postman
   1. Utilise Postman pour demarrer une session de formation via l'API
   2. Formation gitops
   3. Au moins 2 stagaires
2. Support d'authentification avec Roles
   1. Role admin
   2. Role formateur
   3. Role stagiaire
   4. Role BOF

## Use Cases
Les use case sont stocké dans le document [Réflexion Environments de Formation](/ox-cafe/Documentation/Réflexion environnements de formation.docx)

## Authors and acknowledgment
- Gilbert Minh - conception de OxForm Coder et dessins archis pour Ox-CAFE
- Aurelie De Paz - conception maquette pour UX Ox-CAFE
- Frédéric Lannic - requirements collecting and pilotage Ox-CAFE
