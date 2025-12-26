import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class ExpenseRepository {
    public final ExpenseTracker expenseTracker;
    public ExpenseRepository(ExpenseTracker expenseTracker) {
        this.expenseTracker = expenseTracker;
    }

    public void save(List<Expense> expenseList) throws IOException {
        try (PrintWriter writer = new PrintWriter(new File("expenses.csv"))){
            writer.println("Category, Amount, Note");
            for (Expense expense : expenseList) {
                writer.println(expense.getCategory() + "," + expense.getAmount() + "," + expense.getNote());
            }
        } catch (FileNotFoundException e) {
            System.out.println("Error creating file: " + e.getMessage());
        }
    }

    public void load() {
        String note;
        List<Expense> expenses = new ArrayList<>();
        String line;
        boolean firstLine = true;
        try (BufferedReader br = new BufferedReader(new FileReader("expenses.csv"))) {
            while ((line = br.readLine()) != null) {
                System.out.println("Read line: " + line);
                if (firstLine) {
                    firstLine = false;
                    continue;
                }

                String[] fields = line.split(",");
                if (fields.length >= 2) {
                    String category = fields[0];
                    double amount = Double.parseDouble(fields[1]);
                    if (fields.length > 2) {
                        note = fields[2];
                    } else {
                        note = "";
                    }
                    expenseTracker.addExpense(category, amount, note);
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
