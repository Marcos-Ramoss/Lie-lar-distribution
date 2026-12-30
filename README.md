# Lie Lar — Catálogo Digital e Futura Distribuidora B2B

Monólito modular fullstack em **Java 17 + Spring Boot 4.1.4** (backend) e **Angular 21 + PrimeNG 21** (frontend), preparado para evoluir de catálogo público e painel administrativo para portal B2B de lojistas.

## Estrutura do repositório

- `backend/` — API REST Spring Boot (namespace provisório `br.com.lielar.catalogo`), Maven Wrapper, OpenAPI, Security base, `ProblemDetail` e perfis (`local`, `test`, `prod`).
- `frontend/` — Aplicação Angular 21 (Standalone Components, Lazy Loading), PrimeNG 21 (`@primeuix/themes` Aura com tema monocromático), PrimeIcons 7 e SCSS modular.
- `.docs/skill/` — Prompt inicial e skills de arquitetura, frontend e modelagem de banco.
- `.env.example` — Modelo de variáveis de ambiente (sem segredos).

## Pré-requisitos locais

- **Java 17 LTS**
- **Node.js 22 LTS** (`22.12+`) e **npm**
- Sem exigência de Docker para execução local.

## Como executar localmente

### Backend

```powershell
cd backend
.\mvnw.cmd spring-boot:run
```

O perfil padrão é `local` (com autoconfiguração de DataSource/Flyway desabilitada até que as credenciais do PostgreSQL/Supabase sejam configuradas).

Endpoints disponíveis na fundação:
- Health check customizado: `GET http://localhost:8080/api/v1/health`
- Actuator health: `GET http://localhost:8080/actuator/health`
- Swagger UI: `http://localhost:8080/swagger-ui.html`

Para executar os testes automatizados (perfil `test` com H2 em modo PostgreSQL):

```powershell
cd backend
.\mvnw.cmd clean verify
```

### Frontend

```powershell
cd frontend
npm ci
npm start
```

Acesse `http://localhost:4200`.

Para validar dependências, build de produção e testes:

```powershell
cd frontend
npm ls --depth=0
npm run build
npx ng test --watch=false
```

## Variáveis de ambiente

Consulte [.env.example](.env.example). Nunca versione arquivos `.env` com credenciais reais ou chaves de serviço do Supabase.

## Próximos passos

1. Confirmar decisões de negócio pendentes (namespace oficial, categorias iniciais, política de preços, WhatsApp comercial).
2. Modelar domínio e migrations Flyway (`V1__...`) após validação das credenciais do Supabase.
3. Implementar módulos de autenticação/usuários, categorias/marcas, produtos/variações e mídias.
