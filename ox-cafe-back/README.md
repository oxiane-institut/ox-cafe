# Ox-CAFE Back
API REST qui va permettre au ox-cafe-front de faire les choses suivantes:
- Récuperer la liste des environments de formations
- Récuperer les détails pour un environment de formation
- CRUD un environment de formation basé sur un template (gitops, java, quarkus)
- CRUD des stagaires participant pour un environment de formation

## Ox-Form et les Coder APIs
Pour accomplir ses fonctionalités, ox-cafe-back va communiquer avec le CoderAdmin et les CoderEnfants (sessions/envs-de-formation) via le [Coder API](https://coder.com/docs/reference/api).

Ox-Form represent la partie infrastructure via Coder qui permettre de deployer et configurer les environments de formation. Le repo gitlab d'Ox-Form est l'endroit ou on hébèrge les détails pour le serveur CoderAdmin et CoderEnfant.
- [Les templates pour la création du CoderEnfant](https://git.clever-age.net/oxiane/gitlab-oxiane/formation/tools/coder-template/-/tree/coder-enfant-templates/templates/Coder-Child-Generic-v2?ref_type=heads)
- [Les templates pour création des VMs stagiares](https://git.clever-age.net/oxiane/gitlab-oxiane/formation/tools/coder-template/-/tree/master)

### Coder Admin
Le CoderAdmin est un server Coder mis à disposition comme partie de l'infrastructure Ox-FORM. Sa responsibilité primaire est de deployer les environments de formations (les CoderEnfants avec ses ressources)

ox-cafe-back doit avoir un acces à l'API exposé par CoderAdmin.
- url d'acces
- credentials

### Coder Enfant (Environment de Formation)
Le CoderEnfat est un server Coder deployé par CoderAdmin qui serait responsable pour la gestion des ressources spécifique à la formation en question (gitops, java, quarkus, etc), et pour le deploiement des VMs/Workspaces pour chaque stagiare.

Le CoderEnfant est spécifie dans [son fichier terraform](https://git.clever-age.net/oxiane/gitlab-oxiane/formation/tools/coder-template/-/blob/coder-enfant-templates/templates/Coder-Child-Generic-v2/main.tf?ref_type=heads). Dedans on trouvera des actions nécessaire pour configurer le serveur Codeur pour une formation:
- Configuration avec aws
- Parameter pour liste des stagiares
- Parameter pour nom de formateur
- Parameter pour nom du template
- L'image aws-ami à utilisé
- Scripts de configuration des users et groups (pour formateur et stagiares)
- Scripts de demarrage 
  - configuration du serveur Coder
  - recupération du template dans S3
  - création des workspaces pour chaque stagiare

Pour déployer un CoderEnfant il faut:
- les credentials de la formateur. On utilisera ces credentials pour mettre en place un acces administrateur à l'interface pour le formateur
- le nom (et eventuellement l'id) du template qu'on va deployer (gitops, java, quarkus, etc.)
- TODO ???

Suite au déploiement il faut récuperer les informations suivants:
- API key pour acceder à Coder API
- L'url ou c'est déployé

