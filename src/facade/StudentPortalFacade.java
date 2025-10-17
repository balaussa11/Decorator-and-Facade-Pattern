package facade;

import courses.*;
import java.util.*;

public class StudentPortalFacade {
    private final String studentName;
    private final Map<Course, Integer> progress = new LinkedHashMap<>();

    // leaderboard для всех студентов
    private static final Map<String, Integer> leaderboard = new LinkedHashMap<>();

    public StudentPortalFacade(String studentName) {
        this.studentName = studentName;
    }

    public void enrollInCourse(Course course) {
        progress.put(course, 0);
        System.out.printf("%s enrolled in %s.%n", studentName, course.getName());
    }

    public void startLearning(Course course) {
        if (!progress.containsKey(course)) {
            System.out.println("You must enroll first!");
            return;
        }
        System.out.printf("Starting %s...%n", course.getName());
        course.deliverContent();
        progress.put(course, 50);
    }

    public void completeCourse(Course course) {
        if (!progress.containsKey(course)) return;

        boolean passed = course.complete();
        if (!passed) {
            System.out.println("Course not completed successfully — no certificate or points.");
            return;
        }

        progress.put(course, 100);
        System.out.printf("%s completed %s.%n", studentName, course.getName());

        // выдаём сертификат, если есть
        if (course instanceof CertificateDecorator c)
            c.grantCertificate(studentName);

        // начисляем очки за геймификацию
        if (course instanceof GamificationDecorator g) {
            int points = g.awardPoints();
            leaderboard.put(studentName, leaderboard.getOrDefault(studentName, 0) + points);
        }

        sendNotification("Congratulations! You finished " + course.getName());
    }

    private void sendNotification(String msg) {
        System.out.println("[Notification] " + msg);
    }

    //  общий leaderboard
    public static void showLeaderboard() {
        if (leaderboard.isEmpty()) {
            System.out.println("No students in leaderboard yet.");
            return;
        }
        System.out.println("\n===== Leaderboard =====");
        leaderboard.entrySet().stream()
                .sorted(Map.Entry.<String, Integer>comparingByValue().reversed())
                .forEach(e -> System.out.printf("%s : %d points%n", e.getKey(), e.getValue()));
        System.out.println("========================");
    }
}
