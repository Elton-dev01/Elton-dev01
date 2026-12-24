# Elton Santos

**Aspiring Junior Backend Developer | Full Stack · Networking and infrastructure**

I am pursuing a degree in Systems Analysis and Development at IFPE (Paulista Campus), with technical training and professional experience in telecommunications. I focus on building and integrating APIs, databases and web applications, with an interest in reliability, security and observability.

**Open to internships and junior opportunities** · Recife, Brazil · [LinkedIn](https://www.linkedin.com/in/elton-santos-backend/) · [Português](README.md)

## Technical stack

| Backend | Data | Frontend | Infrastructure and quality |
| --- | --- | --- | --- |
| TypeScript, Node.js, NestJS, Express, Python, FastAPI | PostgreSQL, Redis, SQL | React, JavaScript, HTML, CSS | Docker, Linux, Nginx, GitHub Actions, Prometheus, Grafana, OpenTelemetry, Zabbix |

**Also:** Java 21, object-oriented programming and Swing (desktop applications).

## Study project in development

[**NetOps Desk — network incident management**](https://github.com/Elton-dev01/netops-desk): an AI-assisted study prototype connecting telecommunications and Java backend engineering. REST API, PostgreSQL, Spring Security, audit timeline, optimistic concurrency control, JavaScript dashboard and Docker. [Passing CI on original branch](https://github.com/Elton-dev01/Elton-dev01/actions/runs/51432556102): seven PostgreSQL integration tests, Docker build and Chromium smoke test covering login, incident creation, status transition, audit history and viewer permissions. Actual screenshot available in the workflow artifacts. Now in a standalone repository with [its own CI pipeline](https://github.com/Elton-dev01/netops-desk/actions/workflows/netops-ci.yml), not deployed to production.

## Selected projects

| Project | My contribution | Evidence |
| --- | --- | --- |
| [Building Maintenance Platform](https://github.com/Elton-dev01/Projeto-Desenvolvimento-Web) | Server-side sessions, separate finance process, persistent OCR queue and Python worker, Docker Compose, deployment and structured logs. | [Architecture](https://github.com/Elton-dev01/Projeto-Desenvolvimento-Web/blob/main/docs/arquitetura/README.md) · [Commit-by-commit contributions](https://github.com/Elton-dev01/Projeto-Desenvolvimento-Web/blob/main/docs/arquitetura/CONTRIBUICOES.md) · [API guide](https://github.com/Elton-dev01/Projeto-Desenvolvimento-Web/blob/main/docs/arquitetura/API.md) |
| [IFPE Regulations Assistant (TEIA course)](https://github.com/Elton-dev01/Projeto-TEIA--Assistente-de-Regulamentos-do-IFPE-) | Academic project in Special Topics in Artificial Intelligence (Tópicos Especiais em Inteligência Artificial, TEIA): conversational agent, structured queries, authenticated queue and local inference worker, metrics and distributed traces. | [Technical guide](https://github.com/Elton-dev01/Projeto-TEIA--Assistente-de-Regulamentos-do-IFPE-/blob/codex/evolucao-assistente/GUIA-TECNICO.md) · [Video demo](https://github.com/Elton-dev01/Projeto-TEIA--Assistente-de-Regulamentos-do-IFPE-/blob/codex/evolucao-assistente/docs/demonstracao.mp4) |
| [CDN Demo](https://github.com/Elton-dev01/cdn-demo) | Video caching lab with Nginx, Docker and MikroTik; simulated network latency and a reproducible procedure for comparing cache hits and misses. | [Lab documentation](https://github.com/Elton-dev01/cdn-demo#readme) |
| [Omar 404](https://github.com/Elton-dev01/omar-404) | React interfaces, REST API integration, SQL fixes and real-time event integration with Redis Pub/Sub and Socket.IO. | [Contribution history](https://github.com/Elton-dev01/omar-404#readme) |
| [Julius Finance](https://github.com/Elton-dev01/Projeto-LPOO) | Java Swing login, registration and password recovery interfaces. | [Contribution history](https://github.com/Elton-dev01/Projeto-LPOO#readme) |

Team projects retain their original credits. The repositories distinguish my own implementations, integration work and team contributions, with links to the Git history. Detailed project documentation is primarily in Portuguese.

## Visual evidence

| IFPE · RAG assistant | CDN Demo · Latency test |
| :---: | :---: |
| [![TEIA chat demonstration](https://raw.githubusercontent.com/Elton-dev01/Projeto-TEIA--Assistente-de-Regulamentos-do-IFPE-/ce02dc0a786e226ab7ca30ab4269665a606e5a66/docs/portfolio/teia-demonstracao.jpg)](https://github.com/Elton-dev01/Projeto-TEIA--Assistente-de-Regulamentos-do-IFPE-) | [![Median latency measured in CI](https://raw.githubusercontent.com/Elton-dev01/cdn-demo/9ac985fc36c3ebe29178d7fa329b1766bfff7e71/docs/portfolio/benchmark-latencia.png)](https://github.com/Elton-dev01/cdn-demo) |
| [Video and architecture](https://github.com/Elton-dev01/Projeto-TEIA--Assistente-de-Regulamentos-do-IFPE-) | [Benchmark and code](https://github.com/Elton-dev01/cdn-demo) |

The previews show a frame from the existing TEIA recording and measured results from the controlled CDN lab, not simulated screens.

## Engineering evidence

- **Building Maintenance:** documented 32 direct changes and six merges within the audited delivery; validated an OCR flow using a fictitious invoice.
- **IFPE Regulations Assistant (TEIA):** addressed incomplete RAG results for structured queries; instrumented queue and inference latency. A documented local test with three virtual users passed all 18 checks (not a production capacity benchmark).
- **CDN:** [passing integration pipeline](https://github.com/Elton-dev01/cdn-demo/actions/runs/51408575435): nine HTTP 200 requests and six validated MISS/HIT responses; median TTFB measured in a controlled lab, not a production benchmark.

- **Julius Finance:** [AI-assisted maintenance merged into main](https://github.com/Elton-dev01/Projeto-LPOO/pull/1): reviewed local authentication, password hashing, scoped operations and disposable SQLite setup. [Seven passing tests](https://github.com/Elton-dev01/Projeto-LPOO/actions/runs/51428891570) and [passing post-merge build](https://github.com/Elton-dev01/Projeto-LPOO/actions/runs/51429289606). End-to-end GUI and real SMTP were not tested.
- **Omar 404:** [AI-assisted improvement under review](https://github.com/Elton-dev01/omar-404/pull/1); [passing regression pipeline](https://github.com/Elton-dev01/omar-404/actions/runs/51409213858) with three unit tests, five event integration tests and a frontend build; not merged or deployed.

## Contact

I bring a networking perspective to application development, from infrastructure and request routing to API design and data persistence. I value reproducible environments, clear documentation and testable engineering decisions.

[LinkedIn](https://www.linkedin.com/in/elton-santos-backend/)
