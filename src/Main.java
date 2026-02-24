import java.util.*;

// 1) Course
class Course {

    private String name;
    private String instructor;
    private int credits;

    public Course(String name, String instructor, int credits) {
        this.name = name;
        this.instructor = instructor;
        this.credits = credits;
    }

    public String getName() {
        return name;
    }

    public String getInstructor() {
        return instructor;
    }

    public int getCredits() {
        return credits;
    }

    public String toString() {
        return "Course{name='" + name +
                "', instructor='" + instructor +
                "', credits=" + credits + "}";
    }
}


// 2) AssignmentTask
class AssignmentTask {

    private String title;
    private Course course;
    private int estimatedHours;
    private int daysUntilDue;
    private boolean completed;

    public AssignmentTask(String title, Course course,
                          int estimatedHours, int daysUntilDue) {
        this.title = title;
        this.course = course;
        this.estimatedHours = estimatedHours;
        this.daysUntilDue = daysUntilDue;
        this.completed = false;
    }

    public String getTitle() {
        return title;
    }

    public Course getCourse() {
        return course;
    }

    public int getEstimatedHours() {
        return estimatedHours;
    }

    public int getDaysUntilDue() {
        return daysUntilDue;
    }

    public boolean isCompleted() {
        return completed;
    }

    public void markCompleted() {
        completed = true;
    }

    public boolean isUrgent() {
        return daysUntilDue <= 2 && !completed;
    }

    public String toString() {
        return "AssignmentTask{title='" + title +
                "', course='" + course.getName() +
                "', estHours=" + estimatedHours +
                ", dueIn=" + daysUntilDue +
                ", completed=" + completed + "}";
    }
}


// 3) StudySession
class StudySession {

    private Course course;
    private int minutes;

    public StudySession(Course course, int minutes) {
        this.course = course;
        this.minutes = minutes;
    }

    public Course getCourse() {
        return course;
    }

    public int getMinutes() {
        return minutes;
    }

    public double hours() {
        return minutes / 60.0;
    }

    public String toString() {
        return "StudySession{course='" +
                course.getName() +
                "', minutes=" + minutes + "}";
    }
}


// 4) CampusLifeApp
public class Main {

    public static void main(String[] args) {

        //Courses:
        Course oop = new Course("OOP", "Dr. Lee", 6);
        Course discrete = new Course("Discrete Math", "Prof. Kim", 5);
        Course english = new Course("English", "Ms. Brown", 3);

        List<Course> courses = Arrays.asList(oop, discrete, english);


        // ASSIGNMENT:
        AssignmentTask t1 = new AssignmentTask("Lab 1", oop, 3, 1);
        AssignmentTask t2 = new AssignmentTask("Project", oop, 8, 5);
        AssignmentTask t3 = new AssignmentTask("Homework 2", discrete, 4, 2);
        AssignmentTask t4 = new AssignmentTask("Essay", english, 2, 0);
        AssignmentTask t5 = new AssignmentTask("Quiz Prep", discrete, 3, 4);

        List<AssignmentTask> tasks =
                Arrays.asList(t1, t2, t3, t4, t5);


        //Study sessions:
        StudySession s1 = new StudySession(oop, 90);
        StudySession s2 = new StudySession(discrete, 120);
        StudySession s3 = new StudySession(oop, 60);
        StudySession s4 = new StudySession(english, 45);

        List<StudySession> sessions =
                Arrays.asList(s1, s2, s3, s4);


        // PRINT COURSES
        System.out.println("=== COURSES ===");
        for (Course c : courses) {
            System.out.println(c);
        }


        // PRINT ASSIGNMENTS + URGENT
        System.out.println("\n=== ASSIGNMENTS ===");

        for (AssignmentTask t : tasks) {
            System.out.println(t);

            if (t.isUrgent()) {
                System.out.println("  >>> URGENT TASK <<<");
            }
        }


        // TOTAL ESTIMATED HOURS REMAINING
        int totalHours = 0;

        for (AssignmentTask t : tasks) {
            if (!t.isCompleted()) {
                totalHours += t.getEstimatedHours();
            }
        }

        System.out.println("\nTotal estimated hours remaining: "
                + totalHours);


        // TOTAL STUDY TIME PER COURSE
        System.out.println("\n=== TOTAL STUDY TIME PER COURSE ===");

        HashMap<Course, Double> studyTime = new HashMap<>();

        for (StudySession s : sessions) {

            Course course = s.getCourse();
            double hours = s.hours();

            if (studyTime.containsKey(course)) {
                studyTime.put(course,
                        studyTime.get(course) + hours);
            } else {
                studyTime.put(course, hours);
            }
        }

        for (Course c : studyTime.keySet()) {
            System.out.println(c.getName() +
                    ": " + studyTime.get(c) + " hours");
        }


        // MARK ONE TASK COMPLETED
        System.out.println("\n=== MARK TASK COMPLETED ===");

        t1.markCompleted();
        System.out.println("Updated task:");
        System.out.println(t1);


        // NEW TOTAL HOURS
        totalHours = 0;

        for (AssignmentTask t : tasks) {
            if (!t.isCompleted()) {
                totalHours += t.getEstimatedHours();
            }
        }

        System.out.println("New remaining hours: "
                + totalHours);
    }
}