package july16exceptionHandling;

import java.util.Scanner;

public class QuizEvaluator {

        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);

            String[] correctAnswers = {"A", "B", "C", "D", "A"};
            String[] userAnswers = new String[5];

            try {
                System.out.println("Enter your answers for 5 questions (A/B/C/D):");

                for (int i = 0; i < 5; i++) {
                    System.out.print("Question " + (i + 1) + ": ");
                    userAnswers[i] = sc.nextLine().trim().toUpperCase();

                    if (userAnswers[i].equals("")) {
                        throw new Exception("Incomplete answer! Question " + (i + 1) + " is left blank.");
                    }
                }

                int score = 0;
                for (int i = 0; i < 5; i++) {
                    if (userAnswers[i].equals(correctAnswers[i])) {
                        score++;
                    }
                }

                System.out.println("You scored: " + score + " out of 5");

            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            } finally {
                System.out.println("Quiz evaluation complete.");
                sc.close();
            }
        }
    }


