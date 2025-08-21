package july16exceptionHandling;

import java.util.Scanner;

public class ATMWithdrawal {
       public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);

            double balance = 5000;
            try {
                System.out.print("Enter withdrawal amount: ");
                int amount = sc.nextInt();

                if (amount <= 0 || amount % 100 != 0) {
                    throw new Exception("Invalid amount! Enter a positive amount in multiples of 100.");
                }
                if (amount > balance) {
                    throw new Exception("Insufficient balance!");
                }
                balance -= amount;
                System.out.println("Withdrawal successful! Remaining balance: ₹" + balance);

            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            } finally {
                System.out.println("Transaction complete.");
                sc.close();
            }
        }
    }


