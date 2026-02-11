import java.util.*;

public class Main {
    static Scanner sc = new Scanner(System.in);
    static ArrayList<Customer> customers = new ArrayList<>();

    public static void main(String[] args) {

        customers.add(new Customer(1, "Ram", "bcdef", 1000));
        customers.add(new Customer(2, "Sita", "bcdef", 1500));
        customers.add(new Customer(3, "Arun", "bcdef", 2000));

        while (true) {
            System.out.println("\n1. Login");
            System.out.println("2. Purchase");
            System.out.println("3. Exit");
            System.out.print("Choose: ");
            int choice = sc.nextInt();

            if (choice == 1) login();
            else if (choice == 2) purchase();
            else break;
        }
    }

    // FIND CUSTOMER
    static Customer findCustomer(int id) {
        for (Customer c : customers) {
            if (c.getId() == id) {
                return c;
            }
        }
        return null;
    }

    // LOGIN
    static void login() {
        System.out.print("Enter ID: ");
        int id = sc.nextInt();

        System.out.print("Enter Password: ");
        String pass = sc.next();

        String encrypted = Customer.encrypt(pass);

        Customer c = findCustomer(id);

        if (c != null && c.getEncryptedPassword().equals(encrypted)) {
            System.out.println("Login Success!");
            menu(c);
        } else {
            System.out.println("Invalid Login!");
        }
    }

    // LOGIN MENU
    static void menu(Customer c) {
        while (true) {
            System.out.println("\n1. Create Gift Card");
            System.out.println("2. Topup Gift Card");
            System.out.println("3. Print Transactions");
            System.out.println("4. Block Gift Card");
            System.out.println("5. Logout");
            System.out.print("Choose: ");
            int ch = sc.nextInt();

            if (ch == 1) createGift(c);
            else if (ch == 2) topup(c);
            else if (ch == 3) printGifts(c);
            else if (ch == 4) blockGift(c);
            else break;
        }
    }

    // CREATE GIFT CARD
    static void createGift(Customer c) {
        System.out.print("Enter Card No: ");
        String card = sc.next();

        System.out.print("Enter PIN: ");
        String pin = sc.next();

        c.getGiftCards().add(new Gift(card, pin));
        System.out.println("Gift Card Created!");
    }

    // TOPUP
    static void topup(Customer c) {
        System.out.print("Enter Card No: ");
        String card = sc.next();

        for (Gift g : c.getGiftCards()) {
            if (g.getCardNo().equals(card)) {
                System.out.print("Enter Amount: ");
                double amt = sc.nextDouble();
                g.setAmount(g.getAmount() + amt);
                System.out.println("Topup Successful!");
                return;
            }
        }
        System.out.println("Card Not Found!");
    }

    // PRINT TRANSACTIONS
    static void printGifts(Customer c) {
        System.out.println("Gift Cards:");
        for (Gift g : c.getGiftCards()) {
            System.out.println("Card: " + g.getCardNo() + " Amount: " + g.getAmount());
        }
    }

    // BLOCK GIFT CARD
    static void blockGift(Customer c) {
        System.out.print("Enter Card No: ");
        String card = sc.next();

        /*for (Gift g : c.getGiftCards()) {
            if (g.getCardNo().equals(card)) {
                double customerBalance = c.getAmount();
                double giftBalance = g.getAmount();

                c.setAmount(customerBalance + giftBalance);
                g.setAmount(0);

                System.out.println("Gift Card Blocked! Amount moved to customer.");
                return;
            }
        }
        System.out.println("Card Not Found!");*/
        HashMap<Integer, Gift> gifts = c.getGiftCards();
        if(gifts.contains(card.parseInt())){
            Gift g = gifts.get(card.parseInt())
            double customerBalance = c.getAmount();
            double giftBalance = g.getAmount();
            c.setAmount(customerBalance + giftBalance);
            .setAmount(0);
            System.out.println("Gift Card Blocked! Amount moved to customer.");
        }
        else{
            System.out.println("Card Not Found!");
        }
    }
    // PURCHASE
static void purchase() {
    System.out.print("Enter Customer ID: ");
    int id = sc.nextInt();

    Customer c = findCustomer(id);

    if (c == null) {
        System.out.println("Customer Not Found!");
        return;
    }

    System.out.print("Enter Purchase Amount: ");
    double amt = sc.nextDouble();

    if (c.getAmount() >= amt) {
        c.setAmount(c.getAmount() - amt);
        System.out.println("Purchase Successful!");
        System.out.println("Remaining Balance: " + c.getAmount());
    } else {
        System.out.println("Insufficient Balance!");
    }
}

}

