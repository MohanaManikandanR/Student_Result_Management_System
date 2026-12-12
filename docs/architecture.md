# Architecture

```mermaid
flowchart TD
    U[Console user] --> A[StudentResultManagement]
    A --> S[Student model and grading]
    A --> C[DatabaseConnection]
    C --> M[(MySQL students table)]
    A --> R[Formatted results and reports]
```

The application validates inputs, calculates grades and formats results. DatabaseConnection opens a JDBC connection using environment variables. Prepared statements in StudentResultManagement execute CRUD and aggregate queries. The students table stores ID, name and three marks; its primary key prevents duplicate IDs.
