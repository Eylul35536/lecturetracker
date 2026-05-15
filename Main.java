import java.util.*;

// ENUM
enum Nationality {
    POLISH, EU, NON_EU
}

// STUDENT
class Student {
    String name;
    int lecturesMissed;
    boolean respectsBasics;
    Nationality nationality;
    UUID studentID;

    public Student(String name, int lecturesMissed, boolean respectsBasics, Nationality nationality) {
        this.name = name;
        this.lecturesMissed = lecturesMissed;
        this.respectsBasics = respectsBasics;
        this.nationality = nationality;
        this.studentID = UUID.randomUUID();
    }

    void attendLecture() {
        if (lecturesMissed > 0) lecturesMissed--;
    }

    boolean isAtRisk() {
        return lecturesMissed > 4 && !respectsBasics;
    }
}

// ABSTRACT CLASS
abstract class LectureContent {
    abstract String getTopic();

    void displayLecture() {
        System.out.println("Today's missed knowledge: " + getTopic());
    }
}

// SUBCLASSES
class IntroLecture extends LectureContent {
    String getTopic() { return "Intro to Java"; }
}

class LoopsLecture extends LectureContent {
    String getTopic() { return "Loops"; }
}

class InheritanceLecture extends LectureContent {
    String getTopic() { return "Inheritance"; }
}

class InterfaceLecture extends LectureContent {
    String getTopic() { return "Interfaces"; }
}

// DATABASE
class LectureDatabase {
    static Map<String, LectureContent> lectures = new HashMap<>();

    static {
        lectures.put("Week1", new IntroLecture());
        lectures.put("Week2", new LoopsLecture());
        lectures.put("Week3", new InheritanceLecture());
        lectures.put("Week4", new InterfaceLecture());
    }

    static void displayLectureForWeek(String week) {
        LectureContent lecture = lectures.get(week);
        if (lecture != null) {
            lecture.displayLecture();
        }
    }
}

// INTERFACE
interface LectureJudge {
    boolean shouldPass(Student s);
}

// IMPLEMENTATIONS
class BrutalJudge implements LectureJudge {
    public boolean shouldPass(Student s) {
        return s.lecturesMissed < 3;
    }
}

class MercifulJudge implements LectureJudge {
    public boolean shouldPass(Student s) {
        return s.lecturesMissed < 6;
    }
}

class AIJudge implements LectureJudge {
    public boolean shouldPass(Student s) {
        return (s.lecturesMissed * 0.8 + (s.respectsBasics ? -2 : 2)) < 5;
    }
}

// CUSTOM EXCEPTION
class DeportationAlertException extends Exception {
    public DeportationAlertException(Student s) {
        super("⚠️ Border Alert: " + s.name + " flagged for deportation!");
    }
}

// API
class BorderGuardAPI {
    static void checkDeportationRisk(Student s) throws DeportationAlertException {
        if (s.isAtRisk() && s.nationality == Nationality.NON_EU) {
            throw new DeportationAlertException(s);
        }
    }
}

// MAIN
public class Main {
    public static void main(String[] args) {

        List<Student> students = new ArrayList<>();

        students.add(new Student("Ali", 5, false, Nationality.NON_EU));
        students.add(new Student("Anna", 2, true, Nationality.EU));
        students.add(new Student("John", 6, false, Nationality.NON_EU));
        students.add(new Student("Maria", 1, true, Nationality.POLISH));
        students.add(new Student("Leo", 4, false, Nationality.EU));

        LectureJudge judge = new AIJudge();
        Random rand = new Random();

        for (int week = 1; week <= 4; week++) {

            System.out.println("\n--- Week " + week + " ---");
            LectureDatabase.displayLectureForWeek("Week" + week);

            for (Student s : students) {

                if (rand.nextBoolean()) {
                    s.attendLecture();
                } else {
                    s.lecturesMissed++;
                }

                try {
                    BorderGuardAPI.checkDeportationRisk(s);

                    if (judge.shouldPass(s)) {
                        System.out.println( "Student " + s.name + " passed. The Republic thanks you for your loyalty.");
                    } else {
                        System.out.println("Student " + s.name + " has been reported. Maybe come to loops lecture next life.");
                    }

                } catch (DeportationAlertException e) {
                    System.out.println(e.getMessage());
                }
            }
        }
    }
}