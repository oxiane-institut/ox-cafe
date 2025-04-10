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

## Values configured by ox-cafe
1. The coderAdmin URL (mocked with a locally deployed coder instance)
2. The organisation name (mocked with a default name such as 'coder' but eventually with something like 'oxiane-institut')

## Collect the templateId
Using the name of the training call the request GET "Find Template by Organization and Name"
In the response collect the id (this is done automatically by the Postman script at the moment)

## Verify the existance of the trainer
Using the name of the trainer, call the request GET "User by username"

## Create the workspace
Using the trainingId, the username, the templateId, call the POST "Create Workspace"
The resulting JSON will indicate the details of the created and deployed workspace.
You should be able to view the deployed workspace in the Coder console, or you can run a GET "Workspaces for trainer" and identify the recently created workspace (identified best by the workspace name which is in the formate <trainingName>-<trainingDate>

# CoderSession/CoderEnfant Flow for production environment
The CoderAdmin (from which trainings are created and deployed) is available at https://coder.fmt.oxiane-institut.com
An postman environment called ox-cafe-prod was created to continue using the General Tests collection for production-level testing

## Prereqs
- Make sure Postman is installed
- Import the [Postman Coder API Collection](/General%20Tests.postman_collection.json)
- Import the [Postman Coder API Production Environment Config](/ox-cafe-prod.postman_environment.json)

## Inputs
In order to deploy a CoderEnfant/TrainingEnvironment the following inputs are needed from ox-cafe:
1. Identifiable name of the training
2. The username of the trainer conducting the training, and thus owner of the session (a list of users is managed via the Coder interface)
3. The date of the training

## Collect the template name
In the production environments the templates are stored externaly in S3 and collected by the CoderAdmin to added into the CoderEnfant. Thus the templates destined for the VMs of the trainees are not visible via the CoderAPI. You will have to know, either via the gitlab that stores the different templates, or directly with access to s3 the names of the templates (gitops, quarkus)

## Create the CoderEnfant
Use the predefined request POST "Create CoderEnfant" along with the ox-cafe-prod environment config. Modify the <templateName> and the <trainingDateTrimmed> (YYYYMMDD). Change the trainee_emails value as necessary (a workspace/vm will be launched automatically by the CoderEnfant for each trainee email provided).
The result of the POST will ideally show success with a 201 response and the details of the newly-created environment.
You can access the environment using the the url in the following form: https://<templateName>-<trainingDateTrimmed>.fmt.oxiane-institut.com/
    From the CoderEnfant you should be able to view and access the workspaces deployed for each trainee.
![Example of CoderEnfant for gitops training](/ox-cafe-doc/Images/oxCafeCoderEnfant.png)