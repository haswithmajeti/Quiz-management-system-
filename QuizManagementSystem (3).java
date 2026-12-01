import java.util.Scanner;

class Question {
    private String question;
    private String[] options;
    private int correctAnswer;

    public Question(String question, String[] options, int correctAnswer) {
        this.question = question;
        this.options = options;
        this.correctAnswer = correctAnswer;
    }

    public void displayQuestion(int number) {
        System.out.println("\nQ" + number + ". " + question);
        for (int i = 0; i < options.length; i++) {
            System.out.println((i + 1) + ". " + options[i]);
        }
    }

    public boolean checkAnswer(int answer) {
        return answer == correctAnswer;
    }
}

class Quiz {
    private Question[] questions;
    private int score;

    public Quiz() {
        questions = new Question[] {
            new Question("Which language is platform independent?",
                new String[] {"C", "Java", "Python", "C++"}, 2),
            new Question("Which keyword is used to create an object?",
                new String[] {"class", "static", "new", "void"}, 3),
            new Question("Which method is the entry point of Java?",
                new String[] {"start()", "main()", "run()", "execute()"}, 2),
            new Question("Which concept supports code reusability?",
                new String[] {"Inheritance", "Loop", "Array", "Scanner"}, 1),
            new Question("Which package contains Scanner class?",
                new String[] {"java.io", "java.util", "java.lang", "java.net"}, 2)
        };

        score = 0;
    }

    public void startQuiz(Scanner sc) {
        score = 0;
        System.out.println("\n========== QUIZ STARTED ==========");

        for (int i = 0; i < questions.length; i++) {
            questions[i].displayQuestion(i + 1);
            int answer;

            while (true) {
                System.out.print("Enter your answer (1-4): ");

                if (sc.hasNextInt()) {
                    answer = sc.nextInt();

                    if (answer >= 1 && answer <= 4) {
                        break;
                    }
                } else {
                    sc.next();
                }

                System.out.println("Invalid input! Enter a number from 1 to 4.");
            }

            if (questions[i].checkAnswer(answer)) {
                System.out.println("Correct Answer!");
                score++;
            } else {
                System.out.println("Wrong Answer!");
            }
        }

        displayResult();
    }

    public void displayResult() {
        int total = questions.length;
        double percentage = (score * 100.0) / total;

        System.out.println("\n========== QUIZ RESULT ==========");
        System.out.println("Total Questions : " + total);
        System.out.println("Correct Answers : " + score);
        System.out.println("Wrong Answers   : " + (total - score));
        System.out.printf("Final Score     : %.2f%%%n", percentage);

        if (percentage >= 80) {
            System.out.println("Grade: Excellent!");
        } else if (percentage >= 60) {
            System.out.println("Grade: Good!");
        } else if (percentage >= 40) {
            System.out.println("Grade: Average!");
        } else {
            System.out.println("Grade: Need Improvement!");
        }
    }
}

public class QuizManagementSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Quiz quiz = new Quiz();

        System.out.println("================================");
        System.out.println("       QUIZ MANAGEMENT SYSTEM");
        System.out.println("================================");

        System.out.print("Enter Student Name: ");
        String name = sc.nextLine();

        System.out.println("\nWelcome, " + name + "!");

        while (true) {
            System.out.println("\n1. Start Quiz");
            System.out.println("2. Exit");
            System.out.print("Enter your choice: ");

            if (!sc.hasNextInt()) {
                System.out.println("Invalid choice! Enter 1 or 2.");
                sc.next();
                continue;
            }

            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    quiz.startQuiz(sc);
                    break;

                case 2:
                    System.out.println("Thank you for using Quiz Management System!");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice! Try again.");
            }
        }
    }
}
