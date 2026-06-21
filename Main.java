import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double [] balance = new double[1000];
        String [] name = new String[1000];
        int size = 100;
        boolean running = true;
        
        while (running) {
            System.out.println("Welcome to Codingal Banking Services");
            System.out.println("1. Add customer");
            System.out.println("2. Change customer name");
            System.out.println("3. Check balance");
            System.out.println("4. Deposit money");
            System.out.println("5. Show all accountss");
            System.out.println("6. Exit");

            System.out.print("Enter your choice: ");
            int choice = scanner.nextInt();
            scanner .nextLine(); // Consume the newline character
            
            switch (choice) {
                case 1:
                    System.out.println("Enter customer name: ");
                    name[size] = scanner.nextLine();
                    System.out.println("Enter initial balance: ");
                    balance[size] = scanner.nextDouble();
                    System.out.println("Customer added successfully with account number: " + size);
                    System.out.println("name: " + name[size] + ", balance: " + balance[size]);
                    size++;
                    break;

                case 2:
                    System.out.println("Enter account number: ");
                    int accountNumber = scanner.nextInt();
                    scanner.nextLine(); 
                    if (accountNumber < 100 ||  accountNumber >= size ){
                        System.out.println("Invalid account number.");
                    } else {
                        System.out.println("Enter new name: ");
                        name[accountNumber] = scanner.nextLine();
                        System.out.println("Customer name updated successfully.");
                    }
                    break;

                case 3:
                    System.out.println("Enter account number: ");
                    int accountNumber2 = scanner.nextInt();
                    if (accountNumber2 < 100 || accountNumber2 >= size) {
                        System.out.println("Invalid account number.");
                    } else {
                        System.out.println("Balance for account number " + accountNumber2 + ": " + balance[accountNumber2]);
                    }
                    break;

                case 4:
                    System.out.println("Enter account number: ");
                    int accountNumber3 = scanner.nextInt();
                    if (accountNumber3 < 100 || accountNumber3 >= size) {
                        System.out.println("Invalid account number.");
                    } else {
                        System.out.println("Enter amount to deposit: ");
                        double amount = scanner.nextDouble();
                        balance[accountNumber3] += amount;
                        System.out.println("Deposit successful. New balance: " + balance[accountNumber3]);
                    }
                    break;

                case 5:
                    System.out.println("All Accounts:");
                    for (int i = 100; i < size; i++) {
                        System.out.println("Account Number: " + i + ", Name: " + name[i] + ", Balance: " + balance[i]);
                    }
                    break;
                
                case 6:
                    System.out.println("Exiting the program. Thank you for using Codingal Banking Services.");
                    running = false;
                    break;                    
                        

                

            }

        }
       
    }
        
}