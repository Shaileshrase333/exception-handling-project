package july16exceptionHandling;

import java.util.Scanner;

public class OnlineDeliverySlotValidator {

        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);

            try {
                System.out.print("Enter your delivery slot time (in 24-hour format, e.g., 10 or 18): ");
                int time = sc.nextInt();


                if (time < 9 || time > 21) {
                    throw new Exception("Delivery slot unavailable! Please choose a time between 9 AM to 9 PM.");
                }

                System.out.println("Delivery slot booked successfully at " + time + ":00 hrs.");

            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            } finally {
                sc.close();
                System.out.println("Delivery slot validation complete.");
            }
        }
    }


