# Light Service

Aplicação Spring Boot 4.0.6 em Kotlin 2.2.21 (Java toolchain 24) para controle de iluminação. Interface web Thymeleaf com suporte a agendamento de ações. Projetado para hardware leve, como Raspberry Pi.

## Funcionalidades

- **Interface Web Thymeleaf** — Formulários responsivos com Bootstrap 4 para controlar luzes
- **Controle de Luz** — Endpoints para ligar/desligar via formulários POST
- **Agendamento** — Criar agendamentos com data/hora usando Gijgo date/time pickers
- **Scheduling Automático** — Suporte a TaskScheduler do Spring para execução de ações programadas
- **Python Integration** — Execução de scripts Python (`light-on.py`, `light-off.py`) para controle GPIO

## Requisitos

- JDK 24+ (toolchain configurado como 24)
- Gradle (wrapper incluso)
- Internet para CDNs de frontend (Bootstrap, Gijgo, FontAwesome)
- Python 3 (opcional, para execução dos scripts de controle)

## Build, Testes e Execução

```bash
# Build
./gradlew build

# Desenvolvimento (com hot-reload via devtools)
./gradlew bootRun

# Testes
./gradlew test
```

## Estrutura do Projeto

```
src/main/kotlin/com/giacom/pi/light/
├── LightServiceApplication.kt          — Aplicação principal com @SpringBootApplication
├── controller/
│   ├── IndexController.kt              — Renderiza página inicial
│   ├── LightController.kt              — Endpoints POST /lighton, /lightoff, /schedule
│   └── FormDTO.kt                      — DTO para formulários de agendamento
├── service/
│   └── LightService.kt                 — Lógica de execução de scripts Python
└── schedule/
    └── LightSchedule.kt                — Configuração de agendamentos recorrentes

src/main/resources/
├── templates/
│   └── index.html                      — Página Thymeleaf com formulários
├── static/                             — Assets (CSS, JS, imagens)
└── application.yaml                    — Configurações Spring

build.gradle.kts                         — Dependências e configuração Gradle
```

## Endpoints Principais

| Método | Endpoint | Descrição |
|--------|----------|-----------|
| GET | `/` | Página inicial com formulários |
| POST | `/lighton` | Ligar luz imediatamente |
| POST | `/lightoff` | Desligar luz imediatamente |
| POST | `/schedule` | Criar agendamento de ação |

## Desenvolvimento

- **Package Root:** `com.giacom.pi.light`
- **Kotlin Compiler:** `-Xjsr305=strict` para anotações de nulidade obrigatórias
- **Hot-reload:** Devtools habilitado — reinicio automático ao salvar arquivos
- **IDE Recomendada:** IntelliJ IDEA Community/Ultimate

## Dependências Principais

- **Spring Boot:** 4.0.6 (webmvc, thymeleaf, devtools)
- **Kotlin:** 2.2.21 (kotlin-reflect, jackson-module-kotlin)
- **Frontend:** Bootstrap 4, Gijgo, FontAwesome (via CDN)
- **Testing:** JUnit 5, Spring Boot Test

## Notas

- Agendamentos gerenciados em memória via `FormDTO` e `TaskScheduler`
- Scripts Python executados via `ProcessBuilder` (requer permissões de GPIO no Raspberry Pi)
- Sem banco de dados persistente configurado (expandir conforme necessário)

## Licença

Ver arquivo [LICENSE](LICENSE) para detalhes.