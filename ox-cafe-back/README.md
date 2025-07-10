# Ox-cafe-back

Le rôle du projet ox-cafe-back est de permettre de transformer des actions utilisateur en ordres techniques envoyés aux
codeurs.

Il permet :

- de récupérer les actions effectuées par l'utilisateur depuis le front, pour les transformer en ordre d'actions
  demandées aux codeurs (exemple création d'une nouvelle session de formation).
- de récupérer des données stockées dans la base de données et les envoyer au front (par exemple la liste des formations
  actives ou passées)

# Rôle avec le ox-café-front

API REST permet l'échange de données avec le ox-café-front :

- envoyer au front les données lues depuis la base de données (liste des environments de formations, détails d'un environnment de formation)
- CRUD un environment de formation basé sur un template de formation (template gitops, java, quarkus)
- CRUD des stagaires participant pour un environment de formation

## Rôle avec les API des coders

Pour accomplir ses fonctionalités, ox-cafe-back va communiquer avec le CoderAdmin et les CoderEnfants (
sessions/envs-de-formation) via le [Coder API](https://coder.com/docs/reference/api).

Ox-Form represente la partie infrastructure via Coder qui permettre de deployer et configurer les environments de formation. Le repo gitlab d'Ox-Form est l'endroit ou on hébèrge les détails pour le serveur CoderAdmin et CoderEnfant.

- [Les templates pour la création du CoderEnfant](https://git.clever-age.net/oxiane/gitlab-oxiane/formation/tools/coder-template/-/tree/coder-enfant-templates/templates/Coder-Child-Generic-v2?ref_type=heads)
- [Les templates pour création des VMs stagiares](https://git.clever-age.net/oxiane/gitlab-oxiane/formation/tools/coder-template/-/tree/master)

### Rôle du Coder Admin

Le CoderAdmin est un server Coder mis à disposition comme partie de l'infrastructure de création de VMs Stagiaires.

Sa responsibilité primaire est de deployer les environments de formations (les CoderEnfants avec ses ressources) à partir
de templates pré-existants.

ox-cafe-back doit avoir un acces à l'API exposé par CoderAdmin.

- url d'accès
- credentials

### Rôles du Coder Enfant (Environement de formation)

Le CoderEnfant est un server Coder deployé depuis CoderAdmin avec des paramètres ciblés pour la formation donnée.

Ce CoderEnfant contient les caractéristiques de la formation donnée par le(s) formateur(s) (nom et type de la formation,
nom du formateur, détails des stagiaires...).

Ce codeurEnfant est un serveur qui permet de générer les Vms des stagiaires avec les différents outils spécifiques à la formation OXiane Institut (version java, git, maven...).

Le CoderEnfant est spécifie
dans [son fichier terraform](https://git.clever-age.net/oxiane/gitlab-oxiane/formation/tools/coder-template/-/blob/coder-enfant-templates/templates/Coder-Child-Generic-v2/main.tf?ref_type=heads).

Dans ces groupes de fichiers, se trouverent les actions nécessaires pour configurer le serveur Codeur pour une formation :

- Configuration avec aws
- Parametre pour liste des stagiares
- Parametre pour nom de formateur
- Parametre pour nom du template
- L'image aws-ami à utiliser
- Scripts de configuration des users et groups (pour le formateur et les stagiares)
- Scripts de démarrage
  - configuration du serveur Coder
  - recupération du template dans S3
  - création des workspaces pour chaque stagiare

Pour déployer un CoderEnfant il est nécessaire d'avoir :

- les credentials de la formateur. On utilisera ces credentials pour mettre en place un acces administrateur à
  l'interface pour le formateur
- le nom (et eventuellement l'id) du template qu'on va deployer (gitops, java, quarkus, etc.)
- TODO ???

Suite au déploiement il faut récuperer les informations suivants:

- API key pour acceder à Coder API
- L'url où c'est déployé

# Informations techniques pour le projet

Le projet back est développé en java 21 spring-boot 3.4.4 (voir le pom.xml)

J'utilise maven 3.9.9

```
fredericlanic@mac ox-cafe-back % mvn -v
Apache Maven 3.9.9 (8e8579a9e76f7d015ee5ec7bfcdc97d260186937)
Maven home: /opt/homebrew/Cellar/maven/3.9.9/libexec
Java version: 23.0.2, vendor: Homebrew, runtime: /opt/homebrew/Cellar/openjdk/23.0.2/libexec/openjdk.jdk/Contents/Home
Default locale: fr_FR, platform encoding: UTF-8
OS name: "mac os x", version: "15.5", arch: "aarch64", family: "mac"
```

### Docker

La version de Docker que j'utilise est :

```
fredericlanic@mac ox-cafe-back % docker version
Client:
 Version:           28.0.4
 API version:       1.48
 Go version:        go1.23.7
 Git commit:        b8034c0
 Built:             Tue Mar 25 15:06:09 2025
 OS/Arch:           darwin/arm64
 Context:           desktop-linux

Server: Docker Desktop 4.40.0 (187762)
 Engine:
  Version:          28.0.4
  API version:      1.48 (minimum version 1.24)
  Go version:       go1.23.7
  Git commit:       6430e49
  Built:            Tue Mar 25 15:07:18 2025
  OS/Arch:          linux/arm64
  Experimental:     false
 containerd:
  Version:          1.7.26
  GitCommit:        753481ec61c7c8955a23d6ff7bc8e4daed455734
 runc:
  Version:          1.2.5
  GitCommit:        v1.2.5-0-g59923ef
 docker-init:
  Version:          0.19.0
  GitCommit:        de40ad0
```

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
| :--------------------------------------------: |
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


```
