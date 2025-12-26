import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.IOException;

public class ClearButton implements ActionListener {
    public final ExpenseTracker expenseTracker;
    public final ExpenseForm expenseForm;

    public ClearButton(ExpenseForm expenseForm, ExpenseTracker expenseTracker) {
        this.expenseForm = expenseForm;
        this.expenseTracker = expenseTracker;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        expenseTracker.clearExpenses();
        expenseForm.refreshExpenseDisplay(expenseTracker.getExpenseList());
        try {
            expenseTracker.expenseRepository.save(expenseTracker.getExpenseList());
        } catch (IOException ex) {
            throw new RuntimeException(ex);
        }
    }
}
