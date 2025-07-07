# Ox-CAFE Front

## DEV : How to

Lors du développement de ox-cafe-front, il est conseillé de le lancer par la commande "ng serve".

Il y a un petit proxy de redirection configuré dans le fichier "proxy.conf-dev.json" qui fait une redirection des api vers ox-cafe-back.

Tous les éléments de ox-cafe sont installés en local (la bdd, ox-cafe-front, ox-cafe-back)

/!\ L'accès au serveur est possible uniquement en local.

## Outils à installer pour réaliser le développement front

Pour compléter le front de OX-Cafe, il est nécessaire d'installer :

- Node.js et npm
- Angular CLI

Une documentation pour cela est accessible à https://kinsta.com/fr/base-de-connaissances/installer-angular/#comment-installer-angular

Voici mes versions :

```
node -v

v22.14.0

npm -v

11.3.0

ng --version

19.2.6
```

## SIMI-PROD : Installation du serveur web nginx pour simuler le serveur en prod (optionel)

L'idée ici est d'installer et configurer le serveur web _nginx_ pour pouvoir réaliser des tests d'utilisation en simili prod.

L'url du site sera l'url du serveur _ngix_ et lorsque le ox*cafe_front fera des requêtes vers /api/... \_nginx* redirigera des requêtes vers l'url de ox-cafe-back.

Le but de cette configuration est de pouvoir accéder à ox-cafe depuis nimporte quel poste.

Pour lancer nginx : brew services start nginx

Pour arrêter nginx : bew services stop nginx

### Builder le front

Dans le répertoire ox-cafe-front/ lancer la commande "ng build"
C
ette commande va créer le répertoire "./dist" qui contiendra l'image du site front buildée.

exemple : /Users/fredericlanic/Documents/ox-cafe/ox-cafe-front/dist/ox-cafe-front/browser

### Installer le serveur web nginx

Pour cela, veuillez suivre les instructions depuis le site web :

https://kinsta.com/fr/base-de-connaissances/installer-nginx/

### Configurer le serveur nginx

La configuration proposée fonctionne, elle peut être améliorée.

```
   server {
        listen       80;
        server_name  localhost;

        location / {
	        root /Users/fredericlanic/Documents/ox-cafe/ox-cafe-front/dist/ox-cafe-front/browser;
            index  index.html index.htm;
	        try_files $uri $uri/ /index.html;
        }

        location /api/ {
            proxy_pass http://localhost:8081/api/;
            proxy_http_version 1.1;

                proxy_set_header Host $host;
                proxy_set_header X-Real-IP $remote_addr;
                proxy_set_header X-Forwarded-For $proxy_add_x_forwarded_for;
                proxy_set_header X-Forwarded-Proto $scheme;
        }
    }
```
