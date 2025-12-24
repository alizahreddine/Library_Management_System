# University Library Management (ECE 332)

Java console project that models a university-wide library network (faculties → libraries → resources) with administrators, authentication, resource-specific rules, and a scripted demo in `Main`.

## Features
- Admin tools to add/update/delete resources (`Book`, `eBook`, `PhysicalBook`, `PC`, `Tablet`, `MeetingRoom`), set schedules, and configure per-resource rules (`eBookRules`, `PhysicalBookRules`, `PCRules`, `TabletRules`, `MeetingRoomRules`).
- User model for `Student` and `Professor` with login (`LoginService`), borrowing, renewal, reservation, penalties, and access checks tied to faculty/university.
- Library operations for borrowing/returning/reserving/renewing resources, search by title/author/ISBN/genre, popular/overdue tracking, and penalty waivers.
- In-memory state; generated Javadoc lives in `doc/` (open `doc/index.html`).

## Project Layout
- `src/` – Java sources (no packages; compiled output goes to `bin/`).
- `bin/` – compiled `.class` files if using the included Eclipse setup.
- `doc/` – generated Javadoc and supporting assets.
- `.classpath`, `.project`, `.settings/` – Eclipse project metadata targeting JavaSE-22.

## Requirements
- JDK 22 (matches the Eclipse classpath); JDK 17+ should also work for the current sources.
- No external dependencies or build tools.

## Build and Run
From the project root:

```bash
javac -d bin src/*.java
java -cp bin Main
```

The `Main` program seeds a sample university (faculties, libraries, admins), creates rules, populates resources, and walks through authentication, borrowing, reservations, penalties, and rule demonstrations via console output.

## Notes
- Everything runs in memory; restart to reset state.
- To adjust policies, create new rule objects with `AdminAccount` helpers and assign them to resources before invoking library operations.
- Import into Eclipse as an existing Java project if you prefer an IDE workflow.
