# Note Taking App - Jenkins CI/CD Lab

Pipeline flow:

GitHub -> Jenkins Checkout -> Maven Build/Test -> SonarQube -> Docker Build -> Docker Hub Push

## Local test

mvn clean verify
mvn spring-boot:run

## API

GET  http://localhost:8080/api/notes
POST http://localhost:8080/api/notes

POST JSON:
{
  "title": "Jenkins Lab",
  "content": "Learn CI/CD end to end"
}

## Docker

mvn clean package

docker build -t note-taking-app:local .
docker run --rm -p 8080:8080 note-taking-app:local

## Jenkins placeholders to change

- Jenkins job uses Pipeline script from SCM and points to this GitHub repository.
- Keep credentials ID `github-creds` for Git if the repository is private; configure it in Jenkins SCM settings.
- Configure SonarQube server in Jenkins with name `SonarQube-Local`.
- Replace `YOUR_DOCKERHUB_USERNAME/note-taking-app` in Jenkinsfile.
- Create Jenkins Docker Hub credential with ID `dockerhub-creds`.
