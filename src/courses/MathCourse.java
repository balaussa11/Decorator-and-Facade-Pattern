package courses;

import java.util.Scanner;

// курс по математике
public class MathCourse implements Course {

    @Override
    public void deliverContent() {
        // показывает, чему будем учиться
        System.out.println(" Math Course: Learn basic arithmetic operations.");
    }

    @Override
    public boolean complete() {
        // задачка для проверки знаний
        Scanner sc = new Scanner(System.in);
        System.out.print("Solve this to pass exam: 1 + 2 = ");
        int answer = sc.nextInt();

        // проверка ответа
        if (answer == 3) {
            System.out.println(" Correct! You passed the Math course.");
            return true;
        } else {
            System.out.println(" Incorrect. Try again next time.");
            return false;
        }
    }

    @Override
    public String getName() {
        // название курса
        return "Math Course";
    }
}
