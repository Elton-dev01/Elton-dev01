# NetOps Desk — Gestão de incidentes de rede

Projeto de estudo de backend e full stack, proposto para conectar a experiência de Elton Santos em telecomunicações à engenharia de software. Esta primeira versão foi construída com assistência de IA para estudo, revisão e evolução pelo titular do portfólio; não é um sistema profissional já implantado.

**Java 21 · Spring Boot 4.1 · PostgreSQL · Flyway · Spring Security · Docker Compose · JUnit · JavaScript**

## Funcionalidades

- Autenticação por sessão com dois perfis: operador registra e atualiza; visualizador apenas consulta.
- Registro de incidentes por local, descrição e severidade.
- Estados OPEN → INVESTIGATING → RESOLVED → OPEN, com validação no servidor.
- Histórico com autor, nota, horário e transição persistidos.
- Controle otimista de concorrência: a versão desatualizada recebe HTTP 409.
- Dashboard web responsivo, paginação, API JSON, health check e métricas Prometheus.

## Arquitetura

```mermaid
flowchart LR
  B["Navegador / JavaScript"] -->|"Sessão + CSRF"| C["REST Controller"]
  C --> S["Incident Service / transação"]
  S --> J["JdbcClient / SQL parametrizado"]
  J --> P[("PostgreSQL")]
  S --> M["Micrometer"]
  M --> A["Actuator"]
```

As mudanças de estado e os eventos de histórico pertencem à mesma transação. A atualização usa a versão do registro na cláusula WHERE para rejeitar edições concorrentes. O banco impõe integridade referencial e estados válidos. Flyway aplica a migração inicial.

## Executar localmente

Pré-requisito: Docker com Compose. Copie .env.example para .env e preencha três senhas distintas e longas (operador e visualizador: mínimo de 12 caracteres). Não compartilhe nem versione .env.

```bash
cp .env.example .env
# Edite .env antes de continuar.
docker compose up --build -d
docker compose logs -f app
```

Acesse http://localhost:8080. Os nomes de usuário são operator e viewer. O dashboard não inclui dados iniciais: crie ocorrências fictícias como operador. O ambiente escuta apenas em loopback; não publique diretamente na internet.

## API REST

A autenticação da interface usa sessão e o endpoint /api/session fornece o token CSRF para as mutações. A documentação abaixo presume cliente autenticado.

| Método | Rota | Perfil | Resposta |
| --- | --- | --- | --- |
| GET | /api/incidents?page=0 | Ambos | 200, até 50 registros |
| GET | /api/incidents/{id} | Ambos | 200 / 404 |
| POST | /api/incidents | Operador | 201 / 400 |
| PATCH | /api/incidents/{id}/status | Operador | 200 / 400 / 404 / 409 |
| GET | /api/incidents/{id}/timeline | Ambos | 200 / 404 |

Exemplo de registro: `{"title":"Intermitência no enlace","site":"POP fictício","severity":"HIGH"}`.
Exemplo de transição: `{"status":"INVESTIGATING","version":0,"note":"Verificação iniciada"}`.
O servidor identifica o autor pela sessão, não por campos enviados pelo cliente.

## Qualidade e operação

O pipeline executa Maven verify com PostgreSQL descartável, verifica a sintaxe JavaScript, valida o Compose, constrói a imagem, inicia o ambiente e executa um smoke test no Chromium com login real, criação, transição, histórico e perfil leitor. Os testes cobrem acesso anônimo, perfil leitor, CSRF, validação, transições, auditoria e versão desatualizada. [Execução validada em CI](https://github.com/Elton-dev01/Elton-dev01/actions/runs/51432556102): sete testes, zero falhas, build Docker, smoke test Chromium e captura real disponível no artefato netops-browser. O ambiente foi temporário e não corresponde a uma implantação em produção.

- /actuator/health: status básico sem detalhes.
- /actuator/prometheus: acesso de operador; métricas de HTTP e contador de solicitações de transição por novo estado.
- Credenciais externas ao Git, sessão HttpOnly e proteção CSRF ativa.

## Limites e próximos passos

Aplicação de laboratório local: usuários fixos via variáveis de ambiente, nenhuma integração real de monitoramento, sem SLA, notificações ou autenticação corporativa. Para implantação pública seria necessário TLS, configuração de cookies seguros, gestão persistente de identidades e segredos, limitação de tentativas, revisão de segurança e testes ponta a ponta. A métrica de transições conta solicitações processadas, não substitui o histórico transacional. O frontend usa JavaScript sem framework; React é uma evolução possível.

## Roteiro de estudo

1. Explique a diferença entre Controller, Service e SQL parametrizado.
2. Execute os testes e reproduza uma transição fora de ordem.
3. Reproduza duas alterações com a mesma versão; explique a resposta 409.
4. Compare a interface de operador e de visualizador; investigue a proteção CSRF.
5. Acrescente uma funcionalidade própria, teste-a e registre o motivo da decisão em uma PR.

[Perfil de Elton](https://github.com/Elton-dev01) · Projeto provisório em branch isolada, a migrar para repositório próprio.
