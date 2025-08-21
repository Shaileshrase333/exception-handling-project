package july16exceptionHandling;

import java.util.Scanner;

public class ProductDiscountSystem {

        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);

            try {
                System.out.print("Enter product price: ");
                double price = sc.nextDouble();


                System.out.print("Enter discount percentage: ");
                double discount = sc.nextDouble();


                if (price <= 0) {
                    throw new Exception("Invalid price! Price must be greater than 0.");
                }

                if (discount < 0 || discount > 50) {
                    throw new Exception("Invalid discount! Discount must be between 0% and 50%.");
                }


                double discountedPrice = price - (price * discount / 100);
                System.out.println("Final price after discount: ₹" + discountedPrice);

            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            } finally {
                sc.close();
                System.out.println("Discount calculation complete.");
            }
        }
    }


