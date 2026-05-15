# Lecture Tracker

A Java simulation that tracks student attendance and evaluates lecture performance over a 4-week period.

## Features

- Tracks missed lectures per student
- Simulates random lecture attendance each week
- Evaluates students using different judge strategies (Brutal, Merciful, AI)
- Flags non-EU students at risk with a custom exception
- Displays weekly lecture topics from a lecture database

## Concepts Used

- Enums (`Nationality`)
- Abstract classes (`LectureContent`)
- Interfaces (`LectureJudge`)
- Polymorphism (multiple judge implementations)
- Custom exceptions (`DeportationAlertException`)
- `HashMap` for lecture database
- `UUID` for unique student IDs

## How to Run

```bash
javac Main.java
java Main
```

## Sample Output

```
--- Week 1 ---
Today's missed knowledge: Intro to Java
Student Ali passed. The Republic thanks you for your loyalty.
Student Anna passed. The Republic thanks you for your loyalty.
...
```

## Author

Eylul Kilagoz
