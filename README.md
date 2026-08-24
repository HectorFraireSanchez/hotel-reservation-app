# Landon Hotel Reservation Application

## Overview

This project extends a supplied hotel reservation and scheduling application with bilingual welcome messages, concurrent Java processing, multi-currency price presentation, time-zone conversion, and Docker containerization. The application combines a Spring Boot REST back end with an Angular single-page front end and an H2 database.

## My Contributions

The base reservation application—including its room search, reservation workflow, Spring/JPA structure, Angular layout, and hotel assets—was provided as starter code. My work focused on these additions:

- Added English and French Canadian resource bundles and loaded each welcome message on a separate Java thread.
- Exposed the localized messages through a Spring REST endpoint and displayed them in Angular.
- Presented each room price in USD, CAD, and EUR notation on separate lines.
- Added Java conversion of a scheduled presentation time into ET, MT, and UTC, exposed it through REST, and displayed the results in Angular.
- Rebuilt the Angular production assets so the front end is served with the Spring Boot application.
- Created a Dockerfile, built the image, and verified the application running locally in a Docker Desktop container.

## Technical Highlights

- `WelcomeService` uses `ResourceBundle` with `welcome_en_CA.properties` and `welcome_fr_CA.properties`. Two threads load the messages concurrently, and `join()` ensures both values are ready before the response is returned.
- `WelcomeController` exposes the messages at `GET /welcome`; `AppComponent` requests and renders the returned array.
- `TimezoneService` treats the presentation time as local to the Toronto hotel and uses `ZonedDateTime.withZoneSameInstant` to produce ET, MT, and UTC values. `TimezoneController` exposes them at `GET /timezones`.
- The reservation view displays the supplied room price with `$`, `C$`, and `€` labels. These are presentation formats, not exchange-rate calculations.
- Angular's build output is configured in `src/main/UI/angular.json` to write directly to `src/main/resources/static`. Maven then packages those static assets into the executable Spring Boot JAR.

## Architecture and Technology

| Area | Technology in this repository |
| --- | --- |
| Back end | Java 17, Spring Boot 2.7.2, Spring Web, Spring Data JPA |
| Data | H2 embedded database; MySQL Connector/J 8.0.29 is also declared |
| Front end | Angular 14.1, TypeScript 4.7, RxJS 7.5 |
| Build | Maven Wrapper 3.8.6, Angular CLI 14.1.3, npm |
| Packaging | Executable Spring Boot JAR containing the compiled Angular assets |
| Container | Eclipse Temurin 17 JDK base image |

The REST controllers serve reservation, welcome-message, and presentation-time data. Angular calls those endpoints from the browser. During an Angular production build, hashed browser assets are emitted into Spring Boot's static-resource directory; `mvn package` includes that directory in `D387_sample_code-0.0.2-SNAPSHOT.jar`.

## Running Locally

Prerequisites: JDK 17, Node.js 18 with npm, and Git. The Maven wrapper downloads Maven 3.8.6 when first used.

```bash
git clone <repository-url>
cd hotel-reservation-app/src/main/UI
npm ci
cd ../../..
./mvnw clean package
java -jar target/D387_sample_code-0.0.2-SNAPSHOT.jar
```

On Windows PowerShell, use `..\..\..\mvnw.cmd clean package` from the UI directory or return to the repository root and run `.\mvnw.cmd clean package`. Open `http://localhost:8080` after the application starts.

The Maven build invokes the Angular production build during its `validate` phase, so `npm ci` is required before the first Maven build.

## Testing

Run the Java test suite with:

```bash
./mvnw test
```

The focused tests cover localized message loading and ET/MT/UTC presentation-time conversion, in addition to the supplied Spring context test. Because Maven also runs the Angular build, install UI dependencies first with `npm ci`.

The supplied Angular test can be run separately in an environment with Chrome available:

```bash
cd src/main/UI
npm test
```

## Docker

Build the application JAR first, then build and run the image from the repository root:

```bash
./mvnw clean package
docker build -t landon-hotel .
docker run --name landon-hotel -p 8080:8080 landon-hotel
```

The Dockerfile copies the executable JAR into an Eclipse Temurin Java 17 image and starts it with `java -jar`. I verified the application locally by running this image in a Docker Desktop container.

## Cloud Deployment

For the course submission, I documented an Azure deployment approach: publish the image to a public Docker Hub repository, configure an Azure Container App to use that image, enable external ingress, and route traffic to port 8080. This repository does not contain evidence of a completed Azure deployment, so the cloud work is presented as a documented deployment plan rather than a live environment.

## Project Structure

```text
src/main/java/                 Spring Boot application and REST services
src/main/resources/           Configuration, resource bundles, and built UI assets
src/main/UI/                  Angular source and npm build configuration
src/test/java/                Spring context and focused service tests
pom.xml                       Maven dependencies and Angular/JAR build integration
Dockerfile                    Runtime container definition
```

## Limitations

- Currency values are labeled in three formats but are not converted using exchange rates.
- The H2 database uses a local file and is intended for demonstration; container data is not persistent unless a volume and datasource path are configured.
- The Dockerfile packages a prebuilt JAR rather than building source inside Docker.
- The project uses the course-supplied Spring Boot and Angular versions and has not been broadly modernized.

## Attribution

The base Landon Hotel application was supplied for a university Advanced Java project. This repository demonstrates my modifications and integration work; it does not claim the supplied reservation system or visual design as original work.
