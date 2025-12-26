import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class SubmitButton implements ActionListener {
    private final ExpenseForm expenseForm;
    public final ExpenseTracker expenseTracker;

    public SubmitButton(ExpenseForm expenseForm, ExpenseTracker expenseTracker) {
        this.expenseForm = expenseForm;
        this.expenseTracker = expenseTracker;
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        String categoryText = expenseForm.categoryField.getText();
        double amountText = Double.parseDouble(expenseForm.amountField.getText());
        String noteText = expenseForm.noteField.getText();
        System.out.println(categoryText);
        System.out.println(amountText);
        expenseTracker.addExpense(categoryText, amountText, noteText);
        expenseForm.refreshExpenseDisplay(expenseTracker.getExpenseList());


        expenseForm.categoryField.setText("");
        expenseForm.amountField.setText("");
        expenseForm.noteField.setText("");


    }
}
