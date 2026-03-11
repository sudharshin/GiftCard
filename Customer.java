import java.util.*;

class Customer {
    private int id;
    private String name;
    private String encryptedPassword;
    private double amount;
    private HashMap<Integer,Gift> giftCards = new HashMap<>();

    Customer(int id, String name, String encryptedPassword, double amount) {
        this.id = id;
        this.name = name;
        this.encryptedPassword = encryptedPassword;
        this.amount = amount;
    }

    public int getId() {
        return id;
    }

    public String getEncryptedPassword() {
        return encryptedPassword;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public HashMap<Integer,Gift> getGiftCards() {
        return giftCards;
    }

    // Encryption logic: shift char +1
    static String encrypt(String input) {
        String res = "";
        for (char c : input.toCharArray()) {
            res += (char)(c + 1);
        }
        return res;
    }
}

