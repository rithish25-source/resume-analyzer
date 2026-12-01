# AI Resume Analyzer

Upload a PDF resume, paste a job description, and get a skill match score,
missing skills and improvement suggestions.

## Tech stack
Java 21, Spring Boot 4.1, Spring AI 2.0, Groq API, Apache PDFBox, H2, HTML/JavaScript

## How it works
1. PDFBox extracts the resume text.
2. An LLM returns the skills from both documents and suggestions as structured data.
3. Java code normalizes the skill names and calculates the score.
4. The result is saved in H2. The resume file and its text are not stored.

## Run it
1. Install JDK 21.
2. Create a free API key at https://console.groq.com
3. Set the environment variable `GROQ_API_KEY`.
4. Run `ResumeAnalyzerApplication` and open http://localhost:8080

## API
| Method | Path | Purpose |
|---|---|---|
| POST | /api/analyses | Form data: `resume` (PDF), `jobDescription` |
| GET | /api/analyses | Latest 10 results |

## Limitations
- Scanned (image-only) PDFs are not supported.
- Skill extraction is done by an AI model and can be wrong.
- Resume text is sent to the Groq API.

## Screenshots
![Analysis result](docs/app-result.png)
![Tests passed](docs/tests-passed.png)
![Application started](docs/app-started.png)
![Project structure](docs/project-structure.png)