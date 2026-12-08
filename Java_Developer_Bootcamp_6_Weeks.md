**JAVA DEVELOPER BOOTCAMP**
*Six-week beginner-to-junior-contributor learning programme*

**Learner: Complete beginner  |  Schedule: 3–4 hours/day  |  Delivery: Mostly online****
**Core Java foundation → Spring Boot REST APIs → PostgreSQL/JPA → collaborative project

# Purpose
Prepare a complete beginner to understand Java, write and debug small programs independently, build a layered Spring Boot REST API backed by PostgreSQL, and begin contributing safely to a supervised Java project. Six weeks is an intensive foundation, not a promise of production-level independence.
## Programme design
- Six study days per week; one lighter rest/catch-up day. Plan for 3–4 focused hours on each study day.
- Mostly online: short recorded or live explanations, shared code repository, written tasks, screen-share reviews, and weekly video calls. Meet in person only when practical.
- The learner writes the code. The mentor demonstrates, asks questions, reviews pull requests, and gives hints rather than supplying complete solutions.
- One continuous domain project: a small laboratory sample and order management system. It gives the learner a coherent context from console Java through Spring Boot.
- Use Java 17 or 21 consistently, Maven, IntelliJ IDEA Community or another suitable IDE, Git/GitHub, PostgreSQL, and Postman or IntelliJ HTTP Client. Confirm the Spring Boot version and compatible Java version when generating the project.
## Daily online workflow (3–4 hours)

| Block | Time | What happens |
| --- | --- | --- |
| Recall and check-in | 10–15 min | Learner explains yesterday’s concepts without notes; mentor checks blockers. |
| Concept lesson | 30–40 min | Read the assigned JavaNotes section; discuss terminology and trace a small example. |
| Guided coding | 40–50 min | Mentor shares screen or provides a short demo; learner reproduces and modifies it. |
| Independent practice | 75–90 min | Learner solves tasks alone and commits progress. |
| Review and reflection | 20–30 min | Review code, test edge cases, explain design choices, record questions. |

## Asynchronous communication rules
- Use one GitHub repository and one issue per assignment. Every task states the goal, acceptance criteria, and how to run/test it.
- Learner posts a concise daily update: completed, blocked, next step, and commit/PR link.
- Ask for help with the exact error, relevant code, expected behaviour, actual behaviour, and what has already been tried.
- Use short screen-share sessions for difficult concepts; avoid long lectures. Arrange one scheduled weekly review and an optional midweek check-in.
- Use feature branches and pull requests from Week 3 onward. Never commit passwords, API keys, database credentials, or private data.
# Assessment and progression gates

| Checkpoint | Evidence required before moving on |
| --- | --- |
| End Week 1 | Can write a small console program using variables, input, expressions, decisions, loops, and arrays; can explain each line. |
| End Week 2 | Can model a simple problem with classes/objects, constructors, encapsulation, methods, and basic inheritance/interfaces. |
| End Week 3 | Can use collections, handle exceptions, read/write simple files, use Git branches/commits, and complete a console project. |
| End Week 4 | Can create and test REST endpoints; understands HTTP methods, status codes, DTOs, validation, and dependency injection at an introductory level. |
| End Week 5 | Can persist data with PostgreSQL and Spring Data JPA; understands entity/repository/service/controller responsibilities. |
| End Week 6 | Can deliver a small assigned feature through a branch and pull request, with tests, documentation, and review fixes. |

## Scoring rubric for weekly projects
- Correctness and acceptance criteria: 40%
- Code clarity, naming, structure, and maintainability: 20%
- Testing, validation, and edge cases: 20%
- Explanation, Git history, and ability to respond to review: 20%

# 1. Reference book and scope
Primary reference: David J. Eck, Introduction to Programming Using Java, Version 9, JavaFX Edition (May 2022). The uploaded PDF is a 773-page edition. It is used as the conceptual spine for Core Java: the Java platform and program structure; variables and expressions; control flow; algorithms and debugging; methods; objects and classes; inheritance and interfaces; collections; exceptions; and file I/O.
The book is not intended to be read cover-to-cover during this bootcamp. Read the specified sections selectively, attempt the exercises, and use the chapter quizzes for retrieval practice. Some examples in this edition use JavaFX and the book’s TextIO library; this bootcamp prioritises console Java and Scanner for the first weeks, so do not install JavaFX or copy TextIO examples unless a lesson explicitly asks for them.

| Bootcamp area | JavaNotes 9 reference |
| --- | --- |
| Orientation and Java runtime | Chapter 1, especially §§1.3–1.5; §2.6 for programming environments |
| Variables, types, strings, I/O, expressions | Chapter 2: §§2.1–2.6 |
| Algorithms, decisions, loops, arrays, debugging | Chapter 3: §§3.1–3.8 |
| Methods, parameters, return values, lambdas, packages | Chapter 4: §§4.1–4.8 |
| Objects, constructors, OOP, inheritance, interfaces | Chapter 5: §§5.1–5.7 |
| Collections, generics, exceptions, files | Chapter 7 (arrays/ArrayList), Chapter 8 (exceptions), Chapter 10 (collections/generics), Chapter 11 (I/O) |

## Boundary between the book and Spring Boot
JavaNotes is a Java programming textbook, not a Spring Boot manual. Weeks 4–6 therefore extend the Java foundation with a separate applied Spring Boot curriculum: Spring Boot project structure, inversion of control and dependency injection, Spring MVC/REST, DTOs, validation, exception handling, Spring Data JPA, Hibernate, PostgreSQL, testing, and layered architecture. Those framework topics are mentor-designed additions rather than claims about the contents of Eck’s book.
## Reference discipline
- Read the section before the lesson, not necessarily every page in the chapter.
- Write a one-page summary in the learner’s own words; include one example and two questions.
- Attempt at least two end-of-chapter exercises or quiz questions where suitable.
- If the book’s JavaFX-era examples differ from the selected modern Java setup, preserve the underlying concept and use the bootcamp’s console/Spring examples. Do not mistake JavaFX for a prerequisite to Spring Boot.
# 2. Six-week curriculum overview
## Week 1 — Java foundations and problem solving
Learning outcomes: Set up JDK/IDE/Git; understand Java source, compilation and execution; write console programs; use variables, primitive types, Strings, input/output, operators, conditionals, loops, and arrays; practise tracing and debugging.
Assessment: Deliverable: Student Marks Calculator console application. Learner must explain the flow and handle invalid or out-of-range marks.
Reading: JavaNotes §§1.3–1.5, 2.1–2.6, 3.1–3.8.
## Week 2 — Methods and object-oriented programming
Learning outcomes: Methods, parameters, return values, scope, decomposition, classes, objects, fields, constructors, encapsulation, getters/setters, this, inheritance, polymorphism, abstract classes, and interfaces.
Assessment: Deliverable: Student Registration console application with Student, Course, and StudentService classes; add validation and search.
Reading: JavaNotes Chapter 4 (especially §§4.1–4.4, 4.6–4.8) and Chapter 5 (§§5.1–5.7).
## Week 3 — Core Java tools for real applications
Learning outcomes: ArrayList, List, Set, Map, generics, enums, exceptions, file I/O, basic lambdas/streams, packages, Maven basics, Git/GitHub, debugging, and introductory JUnit 5.
Assessment: Deliverable: Laboratory Sample Register console app. Register and search samples, record test results, validate input, and persist/reload data from a file.
Reading: JavaNotes Chapter 7, Chapter 8, Chapter 10, Chapter 11; revisit Chapter 4 for packages/lambdas.
## Week 4 — Spring Boot and REST fundamentals
Learning outcomes: Create a Spring Boot Maven project; understand application startup, IoC/DI, constructor injection, Spring MVC, controllers, REST resources, HTTP methods/status codes, request/response bodies, DTOs, validation, and error responses.
Assessment: Deliverable: In-memory Student REST API with CRUD endpoints, DTOs, validation, and a consistent error response. Test with Postman or IntelliJ HTTP Client.
Reading: Framework extension. Java foundation from Weeks 1–3; Spring Boot concepts are taught with mentor-provided notes and official project documentation as supplementary references.
## Week 5 — PostgreSQL, JPA, and application layers
Learning outcomes: Relational modelling and SQL; configure PostgreSQL; entities and identifiers; Spring Data repositories; Hibernate/JPA; relationships; service layer; DTO mapping; transactions; configuration via environment variables; tests.
Assessment: Deliverable: Laboratory Sample Management REST API backed by PostgreSQL. Implement sample registration, result recording, search, validation, and centralised error handling.
Reading: Framework extension. Reinforce JavaNotes OOP, collections, exceptions, and program design.
## Week 6 — Integrated project and team contribution
Learning outcomes: Plan features from requirements; design entities and relationships; implement patient/test/order workflows; write tests; use branches and pull requests; review and fix feedback; document setup and API behaviour.
Assessment: Deliverable: Simplified Laboratory Ordering System with patient records, test catalogue, lab orders, order items, status changes, persistence, and documented REST endpoints.
Reading: Synthesis of JavaNotes Core Java plus Weeks 4–5 Spring Boot material.
# 3. Detailed weekly day-by-day plan
## Week 1
### Day 1 — Setup and first Java program
Topics: JDK/JVM/compiler at a high level; source files; main method; compile/run; IDE project; terminal basics; Git repository and first commit.
JavaNotes / study: §§1.3–1.5, 2.1, 2.6
Practice / evidence: Install and verify tools; create HelloWoermzrld; change output; commit.
### Day 2 — Variables, types, Strings, input/output
Topics: Declarations, assignment, primitive types, literals, String, concatenation, Scanner, formatted output.
JavaNotes / study: §§2.2–2.4
Practice / evidence: Personal profile prompt; rectangle area; convert Celsius to Fahrenheit; input two values and print sum.
### Day 3 — Expressions and operators
Topics: Arithmetic, remainder, precedence, relational and boolean operators, type conversion, integer vs floating-point division.
JavaNotes / study: §2.5
Practice / evidence: Build a simple bill calculator; predict expression results before running.
### Day 4 — Decisions
Topics: Boolean conditions, if/else, nested decisions, else-if chains, switch/menu logic.
JavaNotes / study: §§3.1, 3.5–3.6
Practice / evidence: Grade classification; age eligibility; menu-driven unit converter.
### Day 5 — Loops and algorithms
Topics: while, do-while, for, counters/accumulators, loop tracing, pseudocode, termination conditions.
JavaNotes / study: §§3.1–3.4
Practice / evidence: Factorial; multiplication table; sum 1..n; prime test; retry input until valid.
### Day 6 — Arrays, debugging, mini-assessment
Topics: Array creation/indexing/traversal; finding min/max/average; trace tables; breakpoints; test cases.
JavaNotes / study: §§3.2–3.3, 3.8; Chapter 3 exercises/quiz
Practice / evidence: Complete Student Marks Calculator; demo and explain; submit README and source.
## Week 2
### Day 1 — Methods as reusable operations
Topics: Method declarations/calls, static methods, parameters, return values, local scope.
JavaNotes / study: §§4.1–4.4
Practice / evidence: Refactor Week 1 calculator into small methods.
### Day 2 — Classes and objects
Topics: Class vs object, fields, instance methods, object state and behaviour.
JavaNotes / study: §5.1, §5.3
Practice / evidence: Create Student and Course classes; instantiate and display objects.
### Day 3 — Constructors and encapsulation
Topics: Constructors, initialisation, private fields, getters/setters, invariants, this.
JavaNotes / study: §§5.1–5.2, §5.6
Practice / evidence: Create BankAccount with deposit/withdraw rules; reject invalid state.
### Day 4 — Inheritance and polymorphism
Topics: extends, superclass/subclass, overriding, abstract classes, polymorphic references.
JavaNotes / study: §5.5–5.6
Practice / evidence: Model Person/Student/Staff or LaboratoryTest specialisations; explain when inheritance is appropriate.
### Day 5 — Interfaces and composition
Topics: Interface contracts, implements, interface types; prefer composition when there is no true “is-a” relationship.
JavaNotes / study: §5.7, §5.3.4
Practice / evidence: Create Reportable interface; implement in SampleReport and StudentReport.
### Day 6 — OOP mini-project
Topics: Class responsibilities, simple UML sketch, package naming, test scenarios, refactoring.
JavaNotes / study: Chapter 5 exercises/quiz; §4.7
Practice / evidence: Build Student Registration console app; demo and code review.
## Week 3
### Day 1 — Collections
Topics: ArrayList, List, Set, Map, iteration, choosing a collection based on required behaviour.
JavaNotes / study: Chapter 7; Chapter 10 §§10.1–10.3
Practice / evidence: Store samples by ID; prevent duplicate IDs; search by key.
### Day 2 — Generics, enums, lambdas/streams
Topics: Type parameters, generic collections, enum states, lambda basics and simple stream operations.
JavaNotes / study: Chapter 10; §§2.3.5, 4.5
Practice / evidence: Create SampleStatus enum; filter a collection of samples.
### Day 3 — Exceptions and validation
Topics: try/catch/finally, checked vs unchecked at an introductory level, throwing exceptions, defensive input handling.
JavaNotes / study: Chapter 8; §3.7
Practice / evidence: Handle malformed input, missing sample IDs, and invalid result values.
### Day 4 — File I/O
Topics: Paths/files, reading and writing text, resource closing, simple persistence format, file errors.
JavaNotes / study: Chapter 11; §2.4.4
Practice / evidence: Save/load sample records to CSV-like text; document limitations.
### Day 5 — Maven, Git, testing
Topics: Maven project lifecycle/dependencies, packages, Git branch/merge/PR, JUnit test structure and assertions.
JavaNotes / study: §4.6; revisit Chapters 3–5
Practice / evidence: Add unit tests for validation/calculation; open a pull request.
### Day 6 — Sample register release
Topics: Integrate features; manual test checklist; README; clean commits; demonstrate.
JavaNotes / study: Review relevant chapters and exercises
Practice / evidence: Release v1 of console Sample Register; mentor review.
## Week 4
### Day 1 — Spring Boot project
Topics: Spring Initializr, Maven structure, application class, configuration, run/debug, dependency overview.
JavaNotes / study: Supplementary Spring notes
Practice / evidence: Generate project with Spring Web and Validation; run successfully.
### Day 2 — IoC and dependency injection
Topics: Container, beans, component scanning, constructor injection, separation of concerns.
JavaNotes / study: Supplementary Spring notes
Practice / evidence: Create controller/service and inject service through constructor.
### Day 3 — REST controllers
Topics: Resources, routes, JSON, @RestController, mapping annotations, path/query variables, request bodies.
JavaNotes / study: Supplementary Spring notes
Practice / evidence: Build GET and POST endpoints for students.
### Day 4 — HTTP semantics
Topics: GET/POST/PUT/PATCH/DELETE, status codes, idempotency at an introductory level, API testing.
JavaNotes / study: Supplementary HTTP/REST notes
Practice / evidence: Implement CRUD routes and test normal/error cases.
### Day 5 — DTOs and validation
Topics: Request/response DTOs, @Valid, constraints, separation from internal model, exception handling.
JavaNotes / study: Supplementary Spring notes
Practice / evidence: Reject blank names and invalid values; return useful errors.
### Day 6 — API checkpoint
Topics: Layered design, endpoint tests, README, request collection, code review.
JavaNotes / study: Revisit Week 4 notes
Practice / evidence: Complete in-memory Student API; explain request lifecycle.
## Week 5
### Day 1 — SQL and PostgreSQL
Topics: Tables, rows, primary/foreign keys, constraints, SELECT/INSERT/UPDATE/DELETE, joins.
JavaNotes / study: Supplementary database notes
Practice / evidence: Create database and schema; run SQL manually.
### Day 2 — JPA entities
Topics: ORM purpose, entity lifecycle at high level, @Entity, @Id, @GeneratedValue, columns.
JavaNotes / study: Supplementary JPA notes
Practice / evidence: Map Sample entity; configure datasource safely.
### Day 3 — Spring Data repositories
Topics: JpaRepository, derived queries, CRUD, Optional, pagination concept.
JavaNotes / study: Supplementary Spring Data notes
Practice / evidence: Persist and retrieve samples.
### Day 4 — Relationships
Topics: Many-to-one/one-to-many, ownership, foreign keys, fetch behaviour awareness, avoid serialising entity graphs directly.
JavaNotes / study: Supplementary JPA notes
Practice / evidence: Model Sample and TestResult relationship.
### Day 5 — Service layer and transactions
Topics: Controller/service/repository boundaries, DTO mapping, @Transactional, business rules.
JavaNotes / study: Supplementary architecture notes
Practice / evidence: Move business logic to service; add transaction boundary.
### Day 6 — Persistence checkpoint
Topics: Integration tests, schema verification, validation, central error handling, environment config.
JavaNotes / study: Review Weeks 4–5
Practice / evidence: Complete PostgreSQL-backed Lab Sample API.
## Week 6
### Day 1 — Requirements and design
Topics: User stories, acceptance criteria, domain model, API sketch, task breakdown.
JavaNotes / study: Project specification in this document
Practice / evidence: Submit design and task plan before coding.
### Day 2 — Patient and test catalogue
Topics: Entity/repository/service/controller flow; CRUD; DTO validation.
JavaNotes / study: Weeks 4–5 notes
Practice / evidence: Implement patient and test catalogue features.
### Day 3 — Lab orders and order items
Topics: Relationships, order creation, associating tests, business rules, status enum.
JavaNotes / study: JPA and OOP review
Practice / evidence: Create orders with one or more requested tests.
### Day 4 — Retrieval and status updates
Topics: Read endpoints, update status, error cases, transaction consistency.
JavaNotes / study: REST/JPA review
Practice / evidence: Retrieve order details and update status safely.
### Day 5 — Testing and pull requests
Topics: Unit/integration tests, API test collection, code review, bug fixes, documentation.
JavaNotes / study: Testing notes
Practice / evidence: Submit PR with tests and setup instructions.
### Day 6 — Demo and handover
Topics: Demo, explain architecture, discuss trade-offs, backlog, retrospective.
JavaNotes / study: All references
Practice / evidence: Tag v1.0; mentor assigns a small follow-on feature.

# 4. Week 1 — teaching pack
## Week 1 outcome
By the end of this week, the learner should be able to create and run a Java console program, accept input, use variables and expressions, make decisions, repeat operations with loops, process arrays, and debug basic errors. The aim is understanding and independent problem solving—not memorising syntax.
## Preparation checklist
- Install a supported JDK (17 or 21) and verify \`java -version\` and \`javac -version\`.
- Install IntelliJ IDEA Community (or another IDE agreed by mentor) and configure the JDK.
- Install Git; create a GitHub account and a private/public training repository as agreed.
- Create a project folder with \`week-01/day-01\` etc. Keep each exercise in a clearly named class.
- Use console applications only in Week 1. Do not introduce JavaFX, Spring, databases, or frameworks yet.
## Starter command-line check
java -version\\njavac -version\\ngit --version
## First program
public class HelloWorld {\\n    public static void main(String[] args) {\\n        System.out.println("Hello, Java!");\\n    }\\n}
Explain: \`public class HelloWorld\` declares a class; the filename is HelloWorld.java; \`main\` is the entry point used to start this application; \`System.out.println\` writes a line to standard output. Compile with \`javac HelloWorld.java\` and run with \`java HelloWorld\` from the folder containing the class file.
## Day 1 — Setup and first program
### Objectives
- Explain, at a high level, source code, compiler, bytecode/JVM, and program execution.
- Create, compile, run, modify, and commit a Java program.
- Recognise class declaration, main method, statements, braces, and semicolons.
### Teaching sequence
1. Ask the learner to describe what they think happens when a Java program runs.
1. Use JavaNotes §1.3 to explain the Java Virtual Machine and the role of compilation; avoid deep runtime internals.
1. Read §2.1 and inspect the basic application structure.
1. Demonstrate a tiny edit-run cycle. Intentionally remove a semicolon, read the compiler message, and fix it.
1. Create the Git repository and commit the working first program.
### Tasks
- Print name, learning goal, and three lines describing a daily routine.
- Print a simple receipt with item name, quantity, unit price, and total (hard-coded values for now).
- Change the program to print a multi-line menu.
### Exit questions
- What is the difference between source code and compiled output?
- Why must the public class name match the filename?
- What does the main method do in this console application?
## Day 2 — Variables, types, Strings, input/output
### Key ideas
- A variable is a named storage location with a declared type. Initialise variables before using them.
- Primitive types include int, long, double, boolean, and char. String is a reference type used for text.
- Use descriptive lowerCamelCase names. A constant can be declared with \`final\`.
- Scanner can read keyboard input. \`nextInt()\` reads an integer token; \`nextLine()\` reads a line. Be careful when mixing them because the newline after a numeric token may remain in the input buffer.
import java.util.Scanner;\\n\\npublic class ProfileInput {\\n    public static void main(String[] args) {\\n        Scanner input = new Scanner(System.in);\\n        System.out.print("Enter your name: ");\\n        String name = input.nextLine();\\n        System.out.print("Enter your age: ");\\n        int age = input.nextInt();\\n        System.out.println("Hello " + name + ", age " + age);\\n    }\\n}
### Guided exercises
- Ask for length and width; calculate and display rectangle area.
- Ask for temperature in Celsius; convert to Fahrenheit using F = (C × 9/5) + 32. Use double.
- Ask for two numbers and display sum, difference, product, and quotient. Decide what should happen if the divisor is zero.
### Common mistakes
- Using \`int\` where a decimal result is required.
- Confusing \`=\` (assignment) with \`==\` (equality comparison).
- Using \`nextLine()\` immediately after \`nextInt()\` without consuming the pending newline.
- Naming variables with spaces or starting identifiers with a digit.
Reading: JavaNotes §§2.2–2.4, especially variables/types, Strings, text I/O, and Scanner.
## Day 3 — Expressions and operators
### Core syntax
int total = 17 / 5;       // 3: integer division\\ndouble mean = 17.0 / 5;  // 3.4\\nint remainder = 17 % 5;  // 2\\nboolean passed = mean >= 3.0;\\nboolean eligible = age >= 18 && hasId;
Teach arithmetic operators (+, -, *, /, %), comparison operators, boolean operators (&&, ||, !), precedence, and explicit conversion. Make the learner predict results before running code.
### Practice
- Build a shopping-bill calculator with subtotal, discount percentage, and final amount.
- Convert total seconds into hours, minutes, and seconds.
- Given a number of students and groups, calculate full groups and remainder.
- Explain why \`5 / 2\` differs from \`5.0 / 2\`.
Reading: JavaNotes §2.5.
## Day 4 — Decisions
### Decision pattern
if (mark < 0 || mark > 100) {\\n    System.out.println("Invalid mark");\\n} else if (mark >= 80) {\\n    System.out.println("A");\\n} else if (mark >= 70) {\\n    System.out.println("B");\\n} else if (mark >= 60) {\\n    System.out.println("C");\\n} else {\\n    System.out.println("Needs improvement");\\n}
Explain that order matters: the first true branch is executed. Use braces consistently even for one-line branches. Introduce switch for a fixed menu or discrete choice.
### Practice
- Classify a mark into grades using a grading scale agreed by the mentor; reject values outside 0–100.
- Create a menu with options 1) calculate area, 2) convert temperature, 3) exit.
- Given three values, print the largest. Test ties and negative values.
Reading: JavaNotes §§3.1, 3.5–3.6.
## Day 5 — Loops and algorithmic thinking
### Loop patterns
// Count-controlled loop\\nfor (int i = 1; i <= 5; i++) {\\n    System.out.println(i);\\n}\\n\\n// Accumulator pattern\\nint sum = 0;\\nfor (int i = 1; i <= n; i++) {\\n    sum += i;\\n}\\n\\n// Condition-controlled loop\\nwhile (number <= 0) {\\n    System.out.print("Enter a positive number: ");\\n    number = input.nextInt();\\n}
Teach initialisation, condition, update, termination, counters, and accumulators. Use pseudocode before Java. Trace at least one loop by hand in a table.
### Practice
- Calculate factorial for a non-negative integer; define behaviour for 0 and reject negative input.
- Print a multiplication table for a supplied number.
- Determine whether a positive integer is prime.
- Keep asking for a mark until it is between 0 and 100.
- Calculate the sum and average of n entered values.
Reading: JavaNotes §§3.1–3.4; use §3.2 for algorithm development and debugging.
## Day 6 — Arrays, debugging, and Week 1 assessment
### Arrays
int[] marks = {72, 65, 81, 59, 90};\\nint sum = 0;\\nint highest = marks[0];\\nfor (int i = 0; i < marks.length; i++) {\\n    sum += marks[i];\\n    if (marks[i] > highest) {\\n        highest = marks[i];\\n    }\\n}\\ndouble average = (double) sum / marks.length;
Explain zero-based indexing, array length, traversal, and the risk of accessing an index outside the array bounds. Use a debugger breakpoint to inspect \`i\`, \`sum\`, and \`marks[i]\`.
### Week 1 assessed assignment — Student Marks Calculator
Build a console application that asks for a student name and marks for five subjects. It must calculate total and average, classify the average using a grading scale agreed in advance, and report pass/fail using a clearly stated threshold. Reject marks outside 0–100. Use an array and a loop; do not write five separate input statements.
### Acceptance criteria
- Compiles and runs from a clean project.
- Reads the student name and exactly five valid marks.
- Rejects invalid marks and asks again, rather than silently accepting them.
- Calculates total and average correctly, including decimal averages.
- Displays a grade and pass/fail result based on documented thresholds.
- Uses clear variable names and at least one method if the learner is ready; otherwise method extraction is a Week 2 improvement.
- Includes a README with run instructions and at least five test cases.
- Learner can explain the program without reading every line from the screen.
### Suggested test cases

| Case | Input pattern | Expected check |
| --- | --- | --- |
| All zeroes | 0, 0, 0, 0, 0 | Average 0; valid boundary values. |
| All maximum | 100 × 5 | Average 100; valid boundary values. |
| Mixed values | 50, 60, 70, 80, 90 | Average 70; verify grade threshold. |
| Invalid low | -1 for one subject | Reject and request a valid mark. |
| Invalid high | 101 for one subject | Reject and request a valid mark. |

### Week 1 oral review
- Trace a loop and explain when it stops.
- Explain the difference between an array index and an array length.
- Explain why average calculation may require a cast or floating-point operand.
- Describe one compile-time error and one runtime error encountered this week.

# 5. Weeks 2–6 project specifications and teaching notes
## Week 2 project — Student Registration Console App
### Minimum model
- Student: studentId, fullName, email, enrolledCourses; methods to enrol and display summary.
- Course: courseCode, title, creditUnits.
- StudentService: register student, find student by ID, enrol a student in a course.
- Main: menu and console interaction.
Requirements: prevent duplicate student IDs; reject blank names; do not expose fields unnecessarily; use constructors and methods; demonstrate at least one interface or inheritance example only where it makes design sense. Do not force inheritance into the model merely to tick a box.
## Week 3 project — Laboratory Sample Register
### Minimum model and behaviour
- Sample: sampleId, sampleType, collectionDate or simple text date, status, and optional result summary.
- SampleStatus enum: RECEIVED, IN_ANALYSIS, COMPLETED, REJECTED.
- Use a Map keyed by sample ID for lookup and duplicate prevention.
- Use methods for registering, finding, updating, listing, and validating samples.
- Save and load records from a text file. Document the file format and limitations.
- Handle missing files and malformed records without crashing unexpectedly.
## Week 4 Student REST API
### Suggested endpoints

| Method and path | Purpose | Expected response concept |
| --- | --- | --- |
| GET /api/students | List students | 200 OK |
| GET /api/students/{id} | Find one student | 200 OK or 404 Not Found |
| POST /api/students | Create student | 201 Created; validation errors return 400 |
| PUT /api/students/{id} | Replace/update student details | 200 OK or 404 |
| DELETE /api/students/{id} | Delete student | 204 No Content or 404 |

### Suggested package layout
com.example.studentapi\\n  StudentApiApplication.java\\n  controller/StudentController.java\\n  service/StudentService.java\\n  dto/StudentRequest.java\\n  dto/StudentResponse.java\\n  model/Student.java   // in-memory model initially\\n  exception/NotFoundException.java\\n  exception/GlobalExceptionHandler.java
Teach constructor injection rather than field injection. Keep controller methods thin: receive HTTP input, delegate to service, and return an appropriate response. The first version may use an in-memory collection; persistence arrives in Week 5.
## Week 5 Laboratory Sample Management API
### Architecture
HTTP client → Controller → Service → Repository → PostgreSQL\\n                         ↓\\n                    DTO mapping
Minimum entities: Sample and TestResult. Sample has a stable ID, sample type, received date, and status. TestResult belongs to a Sample and stores test name, result value/text, unit where relevant, and recorded timestamp. Keep the first relationship simple; discuss owning side and cascade rules before implementing them.
- Use \`@Entity\`, \`@Id\`, and an appropriate generated identifier.
- Use \`JpaRepository<Sample, Long>\` and repository methods for required lookups.
- Use DTOs at the API boundary; do not expose JPA entities directly as the public API contract.
- Put business rules in a service class and apply \`@Transactional\` to operations that must succeed or fail together.
- Use validation annotations and a central exception handler for consistent errors.
- Read database credentials from environment variables or local untracked configuration; never commit secrets.
## Week 6 integrated project — Simplified Laboratory Ordering System
### Functional requirements
1. Maintain patients: create, retrieve, update, and list patient records. Use synthetic test data only.
1. Maintain a test catalogue: test code, name, specimen type, and active/inactive flag.
1. Create a lab order for a patient with one or more requested tests.
1. Retrieve an order with patient summary, requested tests, creation time, and status.
1. Update order status through a defined sequence such as CREATED → COLLECTED → IN_PROGRESS → COMPLETED; allow REJECTED where justified.
1. Reject orders for unknown patients, unknown/inactive tests, empty test lists, or invalid status transitions.
1. Persist all records in PostgreSQL and provide API tests or a Postman collection.
1. Document how to configure, run, test, and inspect the database.
### Suggested domain model

| Entity | Example fields / relationship |
| --- | --- |
| Patient | id, patientNumber, fullName, dateOfBirth (optional), contact (optional) |
| LabTest | id, code, name, specimenType, active |
| LabOrder | id, orderNumber, patient, createdAt, status, items |
| LabOrderItem | id, order, labTest, itemStatus (optional) |

Do not store real patient data. Use synthetic names and values. Avoid expanding scope into authentication, payments, notifications, microservices, or message brokers during this six-week beginner programme.
## Team workflow and mentor responsibilities
- Mentor writes the initial project brief and acceptance criteria, not the learner’s implementation.
- Learner creates a branch such as \`feature/register-sample\` and opens a pull request.
- Mentor reviews correctness, naming, separation of concerns, tests, and security; comments should explain the reason for requested changes.
- Learner addresses comments and pushes follow-up commits. Merge only after the learner can explain the change.
- Start the learner with isolated tasks: add a field, implement a validation rule, write a repository query, add a DTO, or write tests. Increase scope as reliability improves.
## Suggested first contribution after the bootcamp
Assign one small, bounded issue in an existing project: for example, add a new validation rule and test, implement a simple read endpoint, or improve a repository query. Provide the relevant package map and acceptance criteria. Do not assign security, payments, production database migrations, or transaction-critical workflows as the first independent task.
# 6. Mentor’s weekly review template

| Prompt | What the learner should provide |
| --- | --- |
| What did you build? | A short demo and the relevant commit/PR. |
| What concept can you explain confidently? | Explain it in their own words and use a small example. |
| What failed? | Error message, expected result, actual result, attempted fixes. |
| What edge case did you test? | At least one invalid or boundary input. |
| What will you do next? | One specific next task and its acceptance criteria. |

## Review checklist
- Does the project compile from a clean checkout?
- Are names meaningful and formatting consistent?
- Is each method/class doing a focused job?
- Are invalid inputs and boundary cases considered?
- Are errors handled deliberately rather than hidden?
- Are tests repeatable and relevant?
- Are credentials and private data excluded?
- Can the learner explain the code and the design trade-offs?
# 7. Suggested resource list
- Primary Core Java text: David J. Eck, Introduction to Programming Using Java, Version 9, JavaFX Edition (uploaded PDF). Use the chapter/section map in this document.
- Java API documentation: use it to learn standard classes such as String, Scanner, ArrayList, HashMap, LocalDate, and exceptions. Look up methods rather than memorising them.
- Spring Boot: use the official Spring Initializr and Spring Boot reference documentation as supplementary framework references. Verify version compatibility when starting the project.
- Spring Data JPA: use the official reference documentation for repository interfaces and query methods.
- PostgreSQL: use official documentation/tutorial material for SQL fundamentals.
- JUnit 5: use official user guide or IDE test templates for basic unit tests.
# Final expectations
A successful outcome is not “the learner knows every Java feature.” It is that the learner can read unfamiliar but appropriately scoped code, write small features, debug systematically, use Git responsibly, test their work, and communicate clearly when blocked. At the end of six weeks, continue with a supervised contribution pathway: small tickets, frequent reviews, and gradual responsibility.
