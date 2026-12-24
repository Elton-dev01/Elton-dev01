# Elton Santos

**Desenvolvedor Backend Júnior em formação | Full Stack · Redes e infraestrutura**

Estudante de Análise e Desenvolvimento de Sistemas no IFPE (Campus Paulista), com formação técnica e experiência profissional em Telecomunicações. Meu foco é desenvolver e integrar APIs, bancos de dados e aplicações web, com atenção à arquitetura, segurança, operação e observabilidade.

**Em busca de estágio ou oportunidade júnior** · Recife, PE, Brasil · [LinkedIn](https://www.linkedin.com/in/elton-santos-backend/)

[Read in English](README.en.md)

## Stack tecnológica

| Backend | Dados | Frontend | Infraestrutura e qualidade |
| --- | --- | --- | --- |
| TypeScript, Node.js, NestJS, Express, Python, FastAPI | PostgreSQL, Redis, SQL | React, JavaScript, HTML, CSS | Docker, Linux, Nginx, GitHub Actions, Prometheus, Grafana, OpenTelemetry, Zabbix |

**Também:** Java 21, POO e Swing (aplicações desktop).

## Projeto de estudo em evolução

[**NetOps Desk — gestão de incidentes de rede**](https://github.com/Elton-dev01/netops-desk): protótipo criado com assistência de IA para estudo e evolução, conectando telecomunicações ao backend Java. API REST, PostgreSQL, Spring Security, trilha de auditoria, concorrência otimista, dashboard JavaScript e Docker. [Validação na branch original](https://github.com/Elton-dev01/Elton-dev01/actions/runs/51432556102): sete testes de integração com PostgreSQL, build Docker e smoke test no Chromium (login, criação, transição, histórico e perfil leitor). Captura real disponível nos artefatos do pipeline. Agora em repositório independente, com [pipeline próprio](https://github.com/Elton-dev01/netops-desk/actions/workflows/netops-ci.yml), sem publicação em produção.

## Projetos em destaque

| Projeto | Minha contribuição | Evidências |
| --- | --- | --- |
| [Gestão de Manutenção Predial](https://github.com/Elton-dev01/Projeto-Desenvolvimento-Web) | Sessões no servidor, separação executável do Financeiro, fila persistente e worker PaddleOCR, Docker Compose, deploy e logs estruturados. **NestJS · TypeScript · PostgreSQL · Python** | [Arquitetura](https://github.com/Elton-dev01/Projeto-Desenvolvimento-Web/blob/main/docs/arquitetura/README.md) · [Contribuições](https://github.com/Elton-dev01/Projeto-Desenvolvimento-Web/blob/main/docs/arquitetura/CONTRIBUICOES.md) · [Guia da API](https://github.com/Elton-dev01/Projeto-Desenvolvimento-Web/blob/main/docs/arquitetura/API.md) |
| [Assistente de Regulamentos do IFPE (disciplina TEIA)](https://github.com/Elton-dev01/Projeto-TEIA--Assistente-de-Regulamentos-do-IFPE-) | Projeto da disciplina Tópicos Especiais em Inteligência Artificial (TEIA): agente conversacional, consultas estruturadas, fila autenticada e worker local com Ollama; instrumentação da API, fila e worker. **Python · FastAPI · RAG · Prometheus · Grafana · OpenTelemetry** | [Guia técnico](https://github.com/Elton-dev01/Projeto-TEIA--Assistente-de-Regulamentos-do-IFPE-/blob/codex/evolucao-assistente/GUIA-TECNICO.md) · [Demonstração](https://github.com/Elton-dev01/Projeto-TEIA--Assistente-de-Regulamentos-do-IFPE-/blob/codex/evolucao-assistente/docs/demonstracao.mp4) |
| [CDN Demo](https://github.com/Elton-dev01/cdn-demo) | Laboratório de origem e cache de vídeo, simulação de latência e análise de MISS/HIT em uma rede de demonstração. **Nginx · Docker Compose · Linux · MikroTik · tc/netem** | [Experimento e reprodução](https://github.com/Elton-dev01/cdn-demo#readme) |
| [Omar 404](https://github.com/Elton-dev01/omar-404) | Interfaces React, integração de cadastros com a API, correções SQL e comunicação em tempo real. **React · Express · PostgreSQL · Redis · Socket.IO** | [Contribuições e arquitetura](https://github.com/Elton-dev01/omar-404#readme) |
| [Julius Finance](https://github.com/Elton-dev01/Projeto-LPOO) | Construção e refinamento das telas de login, cadastro e recuperação de senha. **Java · Swing · AWT · SQLite** | [Contribuições de interface](https://github.com/Elton-dev01/Projeto-LPOO#readme) |

Os projetos de equipe mantêm os créditos dos integrantes. Os READMEs distinguem minhas implementações, integrações e contribuições coletivas, com referências ao histórico Git.

## Evidências visuais

| Assistente RAG · IFPE | CDN Demo · Teste de latência |
| :---: | :---: |
| [![Demonstração do chat TEIA](https://raw.githubusercontent.com/Elton-dev01/Projeto-TEIA--Assistente-de-Regulamentos-do-IFPE-/ce02dc0a786e226ab7ca30ab4269665a606e5a66/docs/portfolio/teia-demonstracao.jpg)](https://github.com/Elton-dev01/Projeto-TEIA--Assistente-de-Regulamentos-do-IFPE-) | [![Latência mediana registrada no CI](https://raw.githubusercontent.com/Elton-dev01/cdn-demo/9ac985fc36c3ebe29178d7fa329b1766bfff7e71/docs/portfolio/benchmark-latencia.png)](https://github.com/Elton-dev01/cdn-demo) |
| [Vídeo e arquitetura](https://github.com/Elton-dev01/Projeto-TEIA--Assistente-de-Regulamentos-do-IFPE-) | [Benchmark e código](https://github.com/Elton-dev01/cdn-demo) |

As prévias vêm da gravação existente do TEIA e dos resultados medidos no laboratório CDN, não de telas simuladas.

## Experiência técnica demonstrada

- **Backend:** APIs HTTP, autenticação, controle de acesso, integração com PostgreSQL e processamento assíncrono.
- **Arquitetura:** comunicação entre processos, análise de dependências entre domínios e integração de workers remotos.
- **Infraestrutura:** conteinerização, proxy reverso, cache HTTP, redes e publicação de aplicações.
- **Observabilidade:** health checks, logs estruturados, métricas e rastreamento distribuído.
- **Qualidade:** testes de regressão e integração, pipelines de CI e documentação reproduzível.

## Evidências e resultados

- **Manutenção Predial:** inventário de 32 alterações diretas e seis merges no recorte documentado; validação do fluxo de OCR com uma nota fiscal fictícia.
- **Assistente de Regulamentos (TEIA):** estudo de caso sobre completude das respostas de RAG, consulta estruturada das ofertas e diagnóstico de latência da fila e do modelo. Ensaio local com três usuários virtuais e 18 verificações bem-sucedidas; não é uma medição de capacidade em produção.
- **CDN Demo:** [pipeline de integração aprovado](https://github.com/Elton-dev01/cdn-demo/actions/runs/51408575435): nove requisições HTTP 200 e seis validações MISS/HIT; medianas de TTFB registradas em um laboratório controlado, sem extrapolação para produção.

- **Julius Finance:** [evolução assistida por IA integrada à main](https://github.com/Elton-dev01/Projeto-LPOO/pull/1): autenticação local revisada, hashing de senhas, isolamento de operações e banco SQLite descartável. [Sete testes aprovados](https://github.com/Elton-dev01/Projeto-LPOO/actions/runs/51428891570) e [build pós-merge aprovado](https://github.com/Elton-dev01/Projeto-LPOO/actions/runs/51429289606). Sem validação ponta a ponta da interface ou SMTP real.
- **Omar 404:** [evolução em revisão](https://github.com/Elton-dev01/omar-404/pull/1) com assistência de IA; [pipeline aprovado](https://github.com/Elton-dev01/omar-404/actions/runs/51409213858) com três testes unitários, cinco integrações de eventos e build do frontend, ainda sem merge ou deploy.

## Da rede à aplicação

Minha experiência em telecomunicações complementa minha formação em software: procuro entender o caminho completo da requisição, da rede e do ambiente de execução até a API, a persistência e a interface. Valorizo soluções que possam ser explicadas, testadas e reproduzidas.

**Contato:** [linkedin.com/in/elton-santos-backend](https://www.linkedin.com/in/elton-santos-backend/)
