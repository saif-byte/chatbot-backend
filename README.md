# Prerequisite
* Java 8+ 
* Apache maven

# Environment Variable
set GOOGLE_APPLICATION_CREDENTIALS which is a path to service.json file that we get from google console

# How to run
* Navigate to project root (where pom.xml exists)
* mvn spring-boot:run (run this command in shell)

The server should start running on http://localhost:8080

# Code Description
First I have made the Controller, Service and Configuration 
Structure. The Controller provide websocket end point on which frontend will hit.

A Web Socket Config file is written that register stomp end point

Next a DialogFlow service is created which connect to the REST api for dialogflow es.

In Dialogflow service credentials are being created from service file which then provide access token
which we use in header to send request to DialogFlowEs.

A helper function to format the response to extract fulfillment text from dialogflowes.

