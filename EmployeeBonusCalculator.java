package july16exceptionHandling;

import java.util.Scanner;

public class EmployeeBonusCalculator {


    public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);

            try {

                System.out.print("Enter employee experience (in years): ");
                int experience = sc.nextInt();


                System.out.print("Enter performance rating (1 to 5): ");
                int rating = sc.nextInt();


                if (experience < 0) {
                    throw new Exception("Invalid experience! Experience cannot be negative.");
                }


                if (rating < 1 || rating > 5) {
                    throw new Exception("Invalid rating! Rating should be between 1 and 5.");
                }


                if (rating == 1 || rating == 2) {
                    throw new Exception("No bonus eligible due to low performance rating.");
                }


                double bonus = 0;

                if (experience >= 5) {
                    bonus = 10000 + (rating * 1000);
                } else {
                    bonus = 5000 + (rating * 500);
                }

                System.out.println("Employee is eligible for bonus: ₹" + bonus);

            } catch (Exception e) {
                System.out.println("Exception: " + e.getMessage());
            } finally {
                sc.close();
                System.out.println("Thank you for using the employee bonus calculator.");
            }
        }
    }



