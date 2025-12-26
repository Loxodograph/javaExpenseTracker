//import java.util.HashMap;
//import java.util.List;

import java.util.ArrayList;
import java.util.List;

public class ExpenseTracker {
    public ExpenseForm expenseForm;
    public final ExpenseRepository expenseRepository;
    public List<Expense> expenseList = new ArrayList<>();

    public ExpenseTracker() {
        this.expenseForm = new ExpenseForm(this);
        this.expenseRepository = new ExpenseRepository(this);
    }

    public void createExpenseForm() {
        expenseRepository.load();
        javax.swing.SwingUtilities.invokeLater(() -> expenseForm.draw());
        expenseForm.refreshExpenseDisplay(expenseList);
    }

    public Expense createExpense(String category, double amount, String note) {
        return new Expense(category, amount, note);
    }

    public void addExpense(String category, double amount, String note) {
        expenseList.add(createExpense(category, amount, note));
        expenseForm.refreshExpenseDisplay(expenseList);
    }

    public List<Expense> getExpenseList() {
        return expenseList;
    }

    public void clearExpenses() {
        expenseList.clear();
    }
}

/*

Expense
Budget
ExpenseRepository (CSV, read write)
ExpenseService (business logic)

need to save created expenses

GUI
Need field where added expenses will go
 */