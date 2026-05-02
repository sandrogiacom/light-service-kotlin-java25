# AI Agent Guidelines for light-service-kotlin-java25

## Architecture Overview
This is a Spring Boot 4.0.6 application written in Kotlin 2.2.21, designed as a light control service (likely for Raspberry Pi, based on package naming). It uses Thymeleaf for server-side rendered web UI with Bootstrap 4 styling.

**Key Components:**
- Main application: `src/main/kotlin/com/giacom/pi/light/LightServiceApplication.kt`
- Controllers: `src/main/kotlin/com/giacom/pi/light/controller/` (IndexController, LightController)
- Service: `src/main/kotlin/com/giacom/pi/light/service/LightService.kt`
- Scheduling: `src/main/kotlin/com/giacom/pi/light/schedule/LightSchedule.kt`
- DTO: `src/main/kotlin/com/giacom/pi/light/controller/FormDTO.kt`
- Web UI: `src/main/resources/templates/index.html` with Thymeleaf forms
- Configuration: `src/main/resources/application.yaml` (minimal, only app name)

**Data Flow:**
- Web forms submit to endpoints like `/lighton`, `/lightoff`, `/schedule` (implemented in LightController)
- Scheduling uses FormDTO with start/end dates/times, displayed in a list; Spring TaskScheduler handles timed execution
- Light control via Python scripts executed by LightService

## Developer Workflows
- **Build:** `./gradlew build` (uses Gradle wrapper)
- **Test:** `./gradlew test` (JUnit 5, runs context loading test)
- **Run:** `./gradlew bootRun` (starts Spring Boot app on default port)
- **Debug:** Use IDE Kotlin debugger; devtools enabled for hot reload

## Project Conventions
- **Package Structure:** `com.giacom.pi.light` (organized into subpackages: controller, service, schedule)
- **Kotlin Compiler:** Strict JSR305 nullability (`-Xjsr305=strict`), annotation defaults to param-property
- **Java Toolchain:** Version 24 (despite project name mentioning "java25")
- **Templates:** Thymeleaf with inline scripts for Gijgo date/time pickers (dd/mm/yyyy format)
- **Static Assets:** Served from `src/main/resources/static/` (CSS, images)
- **Testing:** Minimal, only context loading test in `src/test/kotlin/com/giacom/pi/light/LightServiceApplicationTests.kt`

## Patterns & Examples
- **Thymeleaf Forms:** Use `th:action`, `th:object`, `th:field` for binding (see `index.html` lines 34-118)
- **UI Components:** Bootstrap buttons, Gijgo pickers initialized with jQuery (e.g., `$('#startDate').datepicker({format: 'dd/mm/yyyy', uiLibrary: 'bootstrap4'})`)
- **Dependencies:** Spring Boot starters for webmvc/thymeleaf; Jackson Kotlin module for JSON
- **Build Config:** `build.gradle.kts` uses plugins for Kotlin JVM, Spring, and dependency management
- **Controller Patterns:** Use `@Controller` with injected services; handle GET/POST mappings (e.g., `LightController` for `/lighton`, `/lightoff`, `/schedule`)
- **Service Patterns:** Use `@Service` with injected schedulers; execute external processes via `ProcessBuilder` (e.g., `LightService.executePython()` for Python scripts)
- **Scheduling Patterns:** Use `@EnableScheduling` on main class and `@Configuration` with `@Scheduled` for recurring tasks (e.g., `LightSchedule` for daily default scheduling)
- **DTO Patterns:** Data classes for form binding with nullable LocalDate/LocalTime fields (e.g., `FormDTO` for schedule forms)

## Integration Points
- External JS/CSS: Bootstrap 4, FontAwesome, Gijgo (loaded from CDNs)
- Hardware Control: Python scripts (`light-on.py`, `light-off.py`) using RPi.GPIO for Raspberry Pi GPIO pin 18 control
- No external APIs or databases configured yet
- Static icon: `src/main/resources/static/img/light-icon.ico`
