package july16exceptionHandling;

import java.util.Scanner;

public class StudentMarks {


        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);

            try {
                System.out.print("Enter marks for Subject 1: ");
                int m1 = sc.nextInt();

                System.out.print("Enter marks for Subject 2: ");
                int m2 = sc.nextInt();

                System.out.print("Enter marks for Subject 3: ");
                int m3 = sc.nextInt();


                if (m1 < 0 || m1 > 100 || m2 < 0 || m2 > 100 || m3 < 0 || m3 > 100) {
                    throw new Exception("Invalid marks! Marks should be between 0 and 100.");
                }

                double average = (m1 + m2 + m3) / 3.0;


                if (average < 35) {
                    throw new Exception("Fail! Average is less than 35.");
                }


                System.out.println("Pass! Your average is: " + average);


                if (average >= 75) {
                    System.out.println("Grade: A");
                } else if (average >= 60) {
                    System.out.println("Grade: B");
                } else if (average >= 50) {
                    System.out.println("Grade: C");
                } else {
                    System.out.println("Grade: D");
                }

            } catch (Exception e) {
                System.out.println("Exception: " + e.getMessage());
            } finally {
                sc.close();
                System.out.println("Thank you for using the student marks processor.");
            }

            }
}