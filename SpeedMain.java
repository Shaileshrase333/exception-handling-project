package july16exceptionHandling;

import java.util.Scanner;

public class SpeedMain {
           public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);

            try {
                System.out.print("Enter vehicle speed (km/h): ");
                int speed = sc.nextInt();

                if (speed > 120) {
                    throw new Exception("Warning: You are over-speeding!");
                } else if (speed < 0) {
                    throw new Exception("Error: Speed can't be negative!");
                } else {
                    System.out.println("Speed is normal. Keep driving safely.");
                }

            } catch (Exception e) {
                System.out.println(e.getMessage());
                System.out.println("Drive Safe!");
            }

            sc.close();
        }
    }


