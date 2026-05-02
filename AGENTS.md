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
- Web forms submit to GET endpoints `/lighton`, `/lightoff` for immediate control; `/schedule` POST endpoint for scheduled actions (all in LightController)
- Scheduling uses FormDTO with start/end dates/times, displayed in a list; Spring TaskScheduler handles timed execution
- Light control via Python scripts executed by LightService with `ProcessBuilder`
- Timezone: hardcoded to "America/Sao_Paulo" in main application

## Developer Workflows
- **Build:** `./gradlew build` (uses Gradle wrapper)
- **Test:** `./gradlew test` (JUnit 5, runs context loading test)
- **Run:** `./gradlew bootRun` (starts Spring Boot app on port 8080 by default)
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
- **Dependencies:** Spring Boot starters for webmvc/thymeleaf; jackson-module-kotlin (`tools.jackson.module:jackson-module-kotlin`); kotlin-reflect for introspection
- **Build Config:** `build.gradle.kts` uses plugins for Kotlin JVM, Spring, and dependency management
- **Controller Patterns:** Use `@Controller` with injected services; handle GET mappings for immediate actions (e.g., `LightController.makeTheLightOn()` for `/lighton`, `makeTheLightOff()` for `/lightoff`) and POST mappings for scheduled actions (e.g., `scheduleOn()` for `/schedule`)
- **Service Patterns:** Use `@Service` with injected `TaskScheduler` and `ThreadPoolTaskScheduler`; execute external processes via `ProcessBuilder` (e.g., `executePython()` runs `python light-on.py` with error redirection); maintain mutable schedules list as companion object for in-memory state tracking
- **Scheduling Patterns:** Use `@EnableScheduling` on main class and `@Configuration` with `@Scheduled` for recurring tasks (e.g., `LightSchedule` for daily default scheduling at 00:30 to 05:00). LightService injects `TaskScheduler` and `ThreadPoolTaskScheduler` (with `setRemoveOnCancelPolicy(true)`) to track scheduled tasks via `ScheduledFuture` list; dates formatted as "dd/MM/yyyy HH:mm" using SimpleDateFormat
- **DTO Patterns:** Data classes for form binding with nullable LocalDate/LocalTime fields (e.g., `FormDTO` for schedule forms)

## Integration Points
- External JS/CSS: Bootstrap 4, FontAwesome, Gijgo (loaded from CDNs); Gijgo initialized with `$('#startDate').datepicker({format: 'dd/mm/yyyy', uiLibrary: 'bootstrap4'})`
- Hardware Control: Python scripts (`light-on.py`, `light-off.py`) executed via ProcessBuilder; scripts must be in working directory
- Timezone Handling: Application timezone set to "America/Sao_Paulo"; date/time conversions use `Calendar.getInstance(TimeZone.getDefault())` and SimpleDateFormat "dd/MM/yyyy HH:mm"
- Default Schedule: Daily recurring schedule (@Scheduled with fixedRate 86400000ms) turns light on at 00:30 and off at 05:00
- No external APIs or databases configured yet
- Static icon: `src/main/resources/static/img/light-icon.ico`
