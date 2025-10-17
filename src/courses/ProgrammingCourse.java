package courses;

import java.util.Scanner;

// курс по программированию
public class ProgrammingCourse implements Course {

    @Override
    public void deliverContent() {
        // показывает, чему будем учиться
        System.out.println(" Programming Course: Learn Java basics — variables, print statements, arithmetic.");
    }

    @Override
    public boolean complete() {
        // задачка для проверки знаний
        Scanner sc = new Scanner(System.in);
        System.out.println("Task: What will this Java code print?");
        System.out.println("System.out.println(2 * 3);");
        System.out.print("Your answer: ");
        String ans = sc.nextLine().trim();

        // проверка ответа
        if (ans.equals("6") || ans.equalsIgnoreCase("6.0")) {
            System.out.println(" Great! You understand the basics of programming.");
            return true;
        } else {
            System.out.println(" Incorrect. Try again next time.");
            return false;
        }
    }

    @Override
    public String getName() {
        // название курса
        return "Programming Course";
    }
}
