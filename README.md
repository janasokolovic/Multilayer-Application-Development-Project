# Court Case Management Application

## Project Description

This project represents a **court case management system**, developed as part of the *Development of Multilayer Applications* course.  
The application is designed for court administration to track and manage:
- **courtrooms**,  
- **cases**,  
- **participants**,  
- **hearings**.

The goal of the system is to clearly display relationships between these entities and provide functionalities for creating, editing, deleting, and viewing records through a user-friendly interface.

---

## Backend (Spring Boot)

The backend part of the application is built using **Spring Boot** and provides a REST API for communication with the frontend.

### Structure and Architecture

The backend follows a **standard multilayer architecture**, consisting of four main layers:

1. **Controllers**  
   - Handle incoming REST requests.  
   - Annotated with `@RestController` and `@RequestMapping`.  
   - Each request from the frontend is mapped to a specific controller method.  
   - Controllers delegate logic to the service layer to maintain clean and simple code.

2. **Services**  
   - Annotated with `@Service`.  
   - Contain the **business logic** and therefore reduce complexity in controllers.  
   - Services communicate with repositories to execute database operations.  
   - Dependency injection is handled using the `@Autowired` annotation.

3. **Repositories**  
   - Annotated with `@Repository`.  
   - Extend the `JpaRepository` interface, which enables automatic execution of SQL queries **based on method names and parameters**.  
   - Provide efficient database access without writing SQL manually.

4. **Model**  
   - Each class in the *model* package is annotated with `@Entity`, indicating that it will be translated into a database table.  
   - Fields annotated with `@Id` represent **primary keys**.  
   - Relationships between entities (foreign keys) are used to connect data — for example, a *hearing* has a foreign key referring to a *case*.  
   - Dependency injection is performed with `@Autowired`, while **inversion of control (IoC)** is managed by the **Spring container**.

---

### Database and Initial Data

The project includes **SQL scripts** used to populate the database with initial data for courtrooms, cases, participants, and hearings.  
This allows the system to be started and tested immediately without manual data entry.

---

## Frontend (Angular)

The frontend of the application is built using **Angular** and is responsible for data visualization and user interaction.  
It provides an intuitive interface with tables, dialogs, and forms for managing entities.

### Key Features and Components

1. **Services (Angular Services)**  
   - Communicate with the backend by sending HTTP requests (GET, POST, PUT, DELETE).  
   - Synchronize data between the frontend and the database.  
   - Enable all CRUD operations for entities such as *courtroom*, *case*, *participant*, and *hearing*.

2. **Components and Dialogs**  
   - Each main component has dialogs for creating, editing, and deleting records.  
   - **Angular Material** is used for a modern, responsive UI with clean tables, forms, and modals.  
   - Data displayed in tables allows a clear overview of all entities and their relationships.

3. **Directives and Dynamic Data Display**  
   - Uses the following Angular directives:  
     - `*ngFor` to display all table rows (e.g., list of all hearings related to a case via a foreign key),  
     - `*ngIf` to conditionally render elements when a specific condition is met.  
   - These directives enable dynamic content updates based on business logic and application state.

4. **Dependency Injection and Component Communication**  
   - Dependency injection in the frontend is handled through Angular decorators such as `@Injectable`, `@Input`, `@Output`, `@ViewChild`, and `@Parent`.  
   - This allows seamless communication between parent and child components and efficient data sharing across the app.


##  Technologies Used

| **Layer**   | **Technology Stack** |
|--------------|----------------------|
| **Backend**  | Java 17, Spring Boot, Spring Data JPA, Hibernate, MySQL |
| **Frontend** | Angular, TypeScript, Angular Material, HTML, CSS |
| **Build Tools** | Maven (backend), npm (frontend) |
| **Architecture** | RESTful API, Multilayer Architecture (Controller → Service → Repository → Model) |
