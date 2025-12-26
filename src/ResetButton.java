import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class ResetButton implements ActionListener {
    private final ExpenseForm expenseForm;
    public final ExpenseTracker expenseTracker;

    public ResetButton(ExpenseForm expenseForm, ExpenseTracker expenseTracker) {
        this.expenseForm = expenseForm;
        this.expenseTracker = expenseTracker;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        expenseForm.categoryField.setText("");
        expenseForm.amountField.setText("");
        expenseForm.noteField.setText("");
    }
}
