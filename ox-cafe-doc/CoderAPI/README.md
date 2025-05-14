# Coder API Example Requests
The following collections/environments contain examples for solliciting the Coder REST API in order to perform operations pertinant to the OX-Cafe use cases

- Fetch details from Coder Admin
  - List of Users and their details
  - List of Workspaces and their details
  - List of Available Templates
    - NOTE: The templates here correspond to the CoderEnfant (child) workspace that will host a training session/environment. This is not the same as the traning templates.
    - NOTE CONTINUED: The training templates (gitops, quarkus-essentials, java-8, etc...) are recovered from S3 by the CoderAdmin/CoderEnfant launch scripts and automatically loaded into the training environments
- Launch/Stop/Delete training sessions/environments
- Add/Remove/Delete trainees (stagiares) to/from a training
- Launch/Stop/Delete workspaces

## Setup for Coder Admin
If you've used Postman before this might seem trivial. If you haven't, here's what you'll need to get started.

### Make sure to import the environment details (ox-cafe-prod), then configure postman to use this enviroment.
The environment should contain, already, some pre-configured variables that will make filling in request details more simple. There are also a few uses of postman Scripts in order to automatically fill environment variables from requests.

Import the environment config and select it.

## Start a new Environment
The POST "Create Session" will launch a new training session/environment. There are a few details to provide in order to post the request. Examine the URL and the message body
