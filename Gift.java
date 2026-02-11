class Gift {
    private String cardNo;
    private String pin;
    private double amount;

    Gift(String cardNo, String pin) {
        this.cardNo = cardNo;
        this.pin = pin;
        this.amount = 0;
    }

    public String getCardNo() {
        return cardNo;
    }

    public String getPin() {
        return pin;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }
}
