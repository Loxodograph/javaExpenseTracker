public class Expense {

    private final String category;
    private final double amount;
    private final String note;

    public Expense(String category, double amount, String note ) {
        this.category = category;
        this.amount = amount;
        this.note = note;
    }

    public String getCategory() {
        return category;
    }

//    public void setCategory(String category) {
//        this.category = category;
//    }

    public double getAmount() {
        return amount;
    }

//    public void setAmount(double amount) {
//        this.amount = amount;
//    }

    public String getNote() {
        return note;
    }

//    public void setNote(String note) {
//        this.note = note;
//    }
}
