package demo;

import courses.*;
import facade.StudentPortalFacade;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        Scanner scanner = new Scanner(System.in);

        System.out.println("===== Online Education Platform =====");

        while (true) {
            System.out.print("\nEnter your name (or type 'exit' to finish): ");
            String name = scanner.nextLine();
            if (name.equalsIgnoreCase("exit")) break;

            StudentPortalFacade portal = new StudentPortalFacade(name);

            System.out.print("Enter your course year (1, 2, or 3): ");
            int year = scanner.nextInt();
            scanner.nextLine();

            System.out.println("\nAvailable courses:");
            System.out.println("1. Math Course");
            System.out.println("2. Programming Course");
            System.out.print("Enter number: ");
            int choice = scanner.nextInt();
            scanner.nextLine();

            // проверка на доступность курса
            Course selectedCourse = null;
            if (choice == 1) {
                if (year == 1) {
                    selectedCourse = new MathCourse();
                } else {
                    System.out.println(" Math Course is only for 1st-year students!");
                    continue;
                }
            } else if (choice == 2) {
                if (year >= 2) {
                    selectedCourse = new ProgrammingCourse();
                } else {
                    System.out.println(" Programming Course is only for 2nd or 3rd year students!");
                    continue;
                }
            }

            // добавление сертификата и ментора
            System.out.println("\nDo you want to add a certificate? (yes/no)");
            if (scanner.nextLine().equalsIgnoreCase("yes"))
                selectedCourse = new CertificateDecorator(selectedCourse);

            System.out.println("Do you want mentor support? (yes/no)");
            if (scanner.nextLine().equalsIgnoreCase("yes"))
                selectedCourse = new MentorSupportDecorator(selectedCourse);

            //
            selectedCourse = new GamificationDecorator(selectedCourse);

            // процесс обучения
            System.out.println("\nEnrolling in " + selectedCourse.getName() + "...");
            portal.enrollInCourse(selectedCourse);

            System.out.println("\nStarting your learning journey...");
            Thread.sleep(1000);
            portal.startLearning(selectedCourse);

            System.out.println("\nYou're halfway there...");
            Thread.sleep(1000);

            System.out.println("\nCompleting the course...");
            Thread.sleep(1000);
            portal.completeCourse(selectedCourse);

            System.out.println("\n===== Learning finished! =====");
            System.out.println("Thanks for learning with us, " + name + ".");
        }

        // общий рейтинг всех студентов
        StudentPortalFacade.showLeaderboard();
        System.out.println("\n===== Program ended =====");
    }
}
