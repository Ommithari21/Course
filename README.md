# SkillSwap

SkillSwap is a responsive student skill-sharing website built with Spring Boot and a plain HTML, CSS, and JavaScript frontend.

## Features

- Responsive landing page with the purpose and three-step explanation of SkillSwap.
- Eight skill cards loaded from `GET /api/skills`, with category filters and live search.
- Accessible swap form posting a name, a skill to teach, and a skill to learn to `POST /api/submissions`.
- Spring validation and persistent H2 storage at `./data/skillswap`.
- Static assets served by the same Spring Boot application; no separate frontend server is needed.

## Run locally

Requirements: Java 17 or newer and Maven 3.6.3 or newer.

From this directory, run:

```sh
mvn spring-boot:run
```

Open [http://localhost:8080](http://localhost:8080). Maven downloads the Spring Boot dependencies on the first run. To build a runnable jar, use `mvn clean package`, then run `java -jar target/skillswap-1.0.0.jar`.

The server reads its port from `PORT` when set and otherwise uses 8080. H2 data is saved in a local `data` directory. Back up that directory if you need to preserve local submissions.

## API

- `GET /api/skills` returns the available skill catalog as JSON.
- `POST /api/submissions` accepts `{ "name": "...", "teachSkill": "...", "learnSkill": "..." }` and returns the saved record ID and confirmation message. The three fields are required and length-limited.

## Deployment and assessment submission

The assessment requests a public HostPeppy deployment, source-code link, and a Word document or video with the candidate's name and contact details. Hosting credentials, candidate contact details, and a source-code repository URL were not provided, so this project is ready to build but has not been published. See `SUBMISSION.md` for the remaining steps and a draft explanation to personalize.
