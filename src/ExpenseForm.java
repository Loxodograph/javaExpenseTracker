import javax.swing.*;
import java.awt.*;
import java.util.List;


public class ExpenseForm {
    JButton submit;
    JTextField categoryField = new JTextField();
    JTextField amountField = new JTextField();
    JTextArea noteField = new JTextArea();
    public final SubmitButton submitButton;
    public final ResetButton resetButton;
    public final ClearButton clearButton;
    JList<String> expenseJList;
    DefaultListModel<String> expenseListModel = new DefaultListModel<>();


    public ExpenseForm(ExpenseTracker expenseTracker) {
        submitButton = new SubmitButton(this, expenseTracker);
        resetButton = new ResetButton(this, expenseTracker);
        clearButton = new ClearButton(this, expenseTracker);
    }


    public void draw() {
        JFrame jframe = new JFrame("Expense Tracker");
        jframe.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        jframe.setSize(600, 400);
        jframe.setLayout(null);
        jframe.setResizable(false);

        JPanel leftPanel = new JPanel();
        leftPanel.setLayout(null);
        leftPanel.setBounds(0, 0, 100, 400);
        JLabel category = new JLabel("Category: ");
        category.setBounds(25, 25, 150, 50);

        JLabel amount = new JLabel("Amount: ");
        amount.setBounds(25, 75, 150, 50);

        JLabel note = new JLabel("Note: ");
        note.setBounds(25, 125, 150, 50);

        submit = new JButton("Submit");
        submit.setBounds(0, 220, 90, 20);
        submit.setHorizontalTextPosition(SwingConstants.LEFT);
        submit.addActionListener(submitButton);

        JButton reset = new JButton("Reset");
        reset.setBounds(0, 220, 90, 20 );
        reset.setHorizontalTextPosition(SwingConstants.LEFT);
        reset.addActionListener(resetButton);

        JButton clear = new JButton("Clear");
        clear.setBounds(0, 270, 90, 20);
        clear.setHorizontalTextPosition(SwingConstants.LEFT);
        clear.addActionListener(clearButton);


        leftPanel.add(category);
        leftPanel.add(amount);
        leftPanel.add(note);
        leftPanel.add(submit);
        leftPanel.add(clear);

        jframe.add(leftPanel);

        JPanel middlePanel = new JPanel();
        middlePanel.setLayout(null);
        middlePanel.setBounds(100, 0, 150, 400);

        categoryField.setBounds(0, 42, 150, 20);

        amountField.setBounds(0, 92, 150, 20);

        noteField.setBounds(0, 92 + 50, 150, 60);
        noteField.setLineWrap(true);
        noteField.setWrapStyleWord(true);
        JScrollPane scrollPane = new JScrollPane(noteField);
        scrollPane.setBounds(0, 92 + 50, 150, 60);

        middlePanel.add(categoryField);
        middlePanel.add(amountField);
        middlePanel.add(scrollPane);
        middlePanel.add(reset);
        jframe.add(middlePanel);

        JPanel rightPanel = new JPanel();
        rightPanel.setLayout(null);
        rightPanel.setSize(150, 400);
        rightPanel.setBounds(250, 0, 350, 400);


        expenseJList = new JList<>(expenseListModel);
        JScrollPane scrollPane2 = new JScrollPane(expenseJList);
        scrollPane2.setBounds(0, 0, 350, 400);
        rightPanel.add(scrollPane2);
        jframe.add(rightPanel);

        jframe.setVisible(true);
    }

    public void refreshExpenseDisplay(List<Expense> expenses) {
        expenseListModel.clear(); // remove old content
        for (Expense exp : expenses) {
            String text = exp.getCategory() + " - $" + exp.getAmount() + " - " + exp.getNote();
            expenseListModel.addElement(text);
        }
    }
}
