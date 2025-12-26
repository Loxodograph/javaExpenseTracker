import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.IOException;
import java.util.InputMismatchException;

public class SubmitButton implements ActionListener {
    private final ExpenseForm expenseForm;
    public final ExpenseTracker expenseTracker;

    public SubmitButton(ExpenseForm expenseForm, ExpenseTracker expenseTracker) {
        this.expenseForm = expenseForm;
        this.expenseTracker = expenseTracker;
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        String categoryText = expenseForm.categoryField.getText().trim();
        String noteText = expenseForm.noteField.getText().trim();
        String amountRaw = expenseForm.amountField.getText().trim();

        if (categoryText.isEmpty() || amountRaw.isEmpty()) {
            System.out.println("Category and amount are required.");
            return;
        }

        double amountText;
        try {
            amountText = Double.parseDouble(amountRaw);
        } catch (NumberFormatException ex) {
            System.out.println("Amount must be a number.");
            return;
        }

        if (amountText <= 0) {
            System.out.println("Amount must be greater than zero.");
            return;
        }

        expenseTracker.addExpense(categoryText, amountText, noteText);

        try {
            expenseTracker.expenseRepository.save(expenseTracker.getExpenseList());
        } catch (IOException ex) {
            System.out.println("Failed to save expenses.");
            return;
        }

        expenseForm.refreshExpenseDisplay(expenseTracker.getExpenseList());

        expenseForm.categoryField.setText("");
        expenseForm.amountField.setText("");
        expenseForm.noteField.setText("");
    }
}
