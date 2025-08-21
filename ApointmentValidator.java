package july16exceptionHandling;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Scanner;

public class ApointmentValidator {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);

            System.out.print("Enter appointment date (dd-MM-yyyy): ");
            String inputDate = sc.nextLine();

            SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy");
            sdf.setLenient(false);
            try {
                Date appointmentDate = sdf.parse(inputDate);
                Date today = new Date();

                String todayStr = sdf.format(today);
                Date todayDate = sdf.parse(todayStr);

                if (appointmentDate.before(todayDate)) {
                    throw new Exception("Invalid appointment! Date cannot be in the past.");
                }

                System.out.println("Appointment date is valid: " + sdf.format(appointmentDate));

            } catch (java.text.ParseException e) {
                System.out.println("Error: Invalid date format! Please enter date in dd-MM-yyyy format.");
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            } finally {
                System.out.println("Date validation complete.");
                sc.close();
            }
        }
    }

