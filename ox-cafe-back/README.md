# ox-cafe-back

Le rôle du projet ox-cafe-back est de permettre de tranformer des actions utilisateur en ordres techniques envoyés aux
codeurs.
Il permet :

- de récupérer les actions effectuées par l'utilisateur depuis le front, pour les tranformer en ordre d'actions
  demandées aux codeurs (exemple création d'une nouvelle session de formartion).
- de récupérer des données stockées dans la base de données et les envoyer au front (par exemple la liste des formations
  actives ou passées)

# rôle avec le ox-café-front

API REST permet l'échange de données avec le ox-café-front :

- envoyer au front les données lues depuis la base de données (liste des environments de formations, détails d'un
  environnment de formation)
- CRUD un environment de formation basé sur un template de formation (template gitops, java, quarkus)
- CRUD des stagaires participant pour un environment de formation

## rôle avec les API des coders

Pour accomplir ses fonctionalités, ox-cafe-back va communiquer avec le CoderAdmin et les CoderEnfants (
sessions/envs-de-formation) via le [Coder API](https://coder.com/docs/reference/api).

Ox-Form represente la partie infrastructure via Coder qui permettre de deployer et configurer les environments de
formation. Le repo gitlab d'Ox-Form est l'endroit ou on hébèrge les détails pour le serveur CoderAdmin et CoderEnfant.

- [Les templates pour la création du CoderEnfant](https://git.clever-age.net/oxiane/gitlab-oxiane/formation/tools/coder-template/-/tree/coder-enfant-templates/templates/Coder-Child-Generic-v2?ref_type=heads)
- [Les templates pour création des VMs stagiares](https://git.clever-age.net/oxiane/gitlab-oxiane/formation/tools/coder-template/-/tree/master)

### rôle du Coder Admin

Le CoderAdmin est un server Coder mis à disposition comme partie de l'infrastructure de création de VMs Stagiaires. Sa
responsibilité primaire est de deployer les environments de formations (les CoderEnfants avec ses ressources) à partir
de templates pré-existants.

ox-cafe-back doit avoir un acces à l'API exposé par CoderAdmin.

- url d'accès
- credentials

### rôles du Coder Enfant (Environement de formation)

Le CoderEnfant est un server Coder deployé depuis CoderAdmin avec des paramètres ciblés pour la formation donnée. Ce
CoderEnfant contient les caractéristiques de la formation donnée par le(s) formateur(s) (nom et type de la formation,
nom du formateur, détails des stagiaires...).
Ce codeurEnfant est un serveur qui permet de générer les Vms des stagiaires avec les différents outils spécifiques à la
formation OXiane Institut (version java, git, maven...).

Le CoderEnfant est spécifie
dans [son fichier terraform](https://git.clever-age.net/oxiane/gitlab-oxiane/formation/tools/coder-template/-/blob/coder-enfant-templates/templates/Coder-Child-Generic-v2/main.tf?ref_type=heads).
Dans ces groupes de fichiers, se trouverent les actions nécessaires pour configurer le serveur Codeur pour une
formation:

- Configuration avec aws
- Parametere pour liste des stagiares
- Parametere pour nom de formateur
- Parametere pour nom du template
- L'image aws-ami à utiliser
- Scripts de configuration des users et groups (pour le formateur et les stagiares)
- Scripts de démarrage
    - configuration du serveur Coder
    - recupération du template dans S3
    - création des workspaces pour chaque stagiare

Pour déployer un CoderEnfant il est névessaire d'avoir :

- les credentials de la formateur. On utilisera ces credentials pour mettre en place un acces administrateur à
  l'interface pour le formateur
- le nom (et eventuellement l'id) du template qu'on va deployer (gitops, java, quarkus, etc.)
- TODO ???

Suite au déploiement il faut récuperer les informations suivants:

- API key pour acceder à Coder API
- L'url où c'est déployé

# Informations techniques pour le projet

### Docker

Les installations de Docker et de Docker Desktop sur le poste de développement sont à prévoir.
(voir https://docs.docker.com/desktop/setup/install/mac-install/)

Le docker-compose.yaml installe dans docker :

- la base de données PostgreSQL dans docker.
- pgAdmin pour accéder au données

Pour déployer l'image PostgreSQL dans docker : docker-compose up -d
Pour vérifier le fonctionnement du contener : docker ps
Pour arrêter le conteneur : docker-compose down

### Connection entre pgAdmin et PostgreSQL

- host : voir docker-compose.yaml (postgres -> container_name)
- port : voir docker-compose.yaml (postgres -> ports)
- username : voir docker-compose.yaml (postgres -> environment -> POSTGRES_USER)
- password : voir docker-compose.yaml (postgres -> environment -> POSTGRES_PASSWORD)

Pour accéder à pgAdmin : http://localhost:5050

|    Exemple accès à ox-cafe-db avec pg-admin    | 
|:----------------------------------------------:| 
| ![image info](./resources/docker/capture1.png) | 
| ![image info](./resources/docker/capture2.png) | 
| ![image info](./resources/docker/capture3.png) | 
| ![image info](./resources/docker/capture4.png) | 

### Licence Apache 2.0

Ce projet est sous licence Apache 2.0. Vous pouvez l'utiliser, le modifier et le distribuer conformément aux termes de
cette licence.

La commande maven pour mettre à jour tous les fichiers du projet est :

```bash
mvn license:format


