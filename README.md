# Student Result Management System
A console-based Core Java application to manage student academic records.

## Features
Add, update, delete, search and view student records; calculate total, average and grade; validate marks (0–100); reject duplicate IDs; persist records in a local TSV file.

## Run
Requires JDK 8 or later. In the project folder:
```sh
javac StudentResultManagement.java
java StudentResultManagement
```
Three subjects are used: English, Mathematics and Science. Each is out of 100. Any mark below 40 results in F; otherwise grades are based on average: A+ >=90, A >=80, B >=70, C >=60, D >=50, E otherwise. This is an illustrative grading policy, not an institutional standard.

Example: ID S001, name Demo Student, marks 85, 90, 80 yields total 255, average 85.00, grade A. Records are saved in `students.tsv` in the working directory. Use fictional student data only.

## Concepts
Classes, encapsulation, collections (LinkedHashMap), loops, exception handling, CRUD and file I/O. No external dependencies.
