# CoderSession creation flow
This document intends to explain the flow of requests necessary in order to create a new Coder Session for a new training

Because I'm doing this locally, the flow of creating a new Coder Session is more-or-less mocked by deploying a workspace that uses getting started template provided by Coder that creates a Docker container. These API requests will indeed need to be tested on the real environment. It remains a task to figure how to repeatadly do so.

## Prereqs
- Make sure Postman is installed
- Make sure Docker and Coder are running according to the [Getting Started of Coder](https://coder.com/docs/tutorials/quickstart)
- Import the [Postman Coder API Collection](/General%20Tests.postman_collection.json)
- Import the [Postman Coder API Local Environment Config](/ox-cafe-local.postman_environment.json)

## Inputs
The identified inputs that are needed to create a new Session (a workspace representing the session).
1. The identifiable name of the training
2. The username of the trainer conducting the training, and thus owner of the session (Mocked with your github-connected username)
3. The date that the training will be held (Mocked with an arbitrary date in the near future in the format "YYYYMMDDDD")
4. The coderAdmin URL (mocked with a locally deployed coder instance)
5. The organisation name (mocked with a default name such as 'coder'

## Collect the templateId
Using the name of the training call the request GET "Find Template by Organization and Name"
In the response collect the id (this is done automatically by the Postman script at the moment)

## Verify the existance of the trainer
Using the name of the trainer, call the request GET "User by username"

## Create the workspace
Using the trainingId, the username, the templateId, call the POST "Create Workspace"
The resulting JSON will indicate the details of the created and deployed workspace.
You should be able to view the deployed workspace in the Coder console, or you can run a GET "Workspaces for trainer" and identify the recently created workspace (identified best by the workspace name which is in the formate <trainingName>-<trainingDate>
