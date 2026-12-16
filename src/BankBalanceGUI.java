import java.awt.BorderLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;


public class BankBalanceGUI implements ActionListener  {

	private JFrame frame;
	private JPanel panel;
	private JLabel startLabel;
	private JTextField startField;
	private JButton setBalanceButton;
	private JLabel amountLabel;
	private JLabel balanceLabel;
	private JTextField textField;
	private JButton withdrawButton;
	private JButton depositButton;
	private BankAccount account;
	
	public BankBalanceGUI (BankAccount account) {
		this.account = account;
		initialize();
	}
	
	private void initialize() {
		frame = new JFrame();
		frame.setTitle("Bank GUI");
		frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		frame.setSize(800, 500);
		frame.setLayout(new BorderLayout(10, 10));
		frame.setLocationRelativeTo(null);
		
		panel = new JPanel();
		startLabel = new JLabel("Starting Balance");
		startField = new JTextField(10);
		setBalanceButton = new JButton("Set Balance");
		amountLabel = new JLabel("Amount");

		textField = new JTextField(10);
		withdrawButton = new JButton("Withdraw");
		depositButton = new JButton("Deposit");
		balanceLabel = new JLabel("Enter a starting balance");

		// Withdraw and Deposit stay off until a starting balance is set
		withdrawButton.setEnabled(false);
		depositButton.setEnabled(false);

		setBalanceButton.addActionListener(this);
		withdrawButton.addActionListener(this);
		depositButton.addActionListener(this);

		panel.add(startLabel);
		panel.add(startField);
		panel.add(setBalanceButton);
		panel.add(amountLabel);
		panel.add(textField);
		panel.add(withdrawButton);
		panel.add(depositButton);
		panel.add(balanceLabel);

		frame.add(panel, BorderLayout.CENTER);
		
	}
	public void show() {
		this.frame.setVisible(true);
	}
	
	@Override
	public void actionPerformed(ActionEvent e) {
		double amount;

		if (e.getSource() == setBalanceButton) {
			try {
				amount = Double.parseDouble(startField.getText());
			} catch (NumberFormatException ex) {
				balanceLabel.setText("Please enter a valid starting balance");
				return;
			}
			if (amount < 0) {
				balanceLabel.setText("Starting balance cannot be negative");
				return;
			}

			account.deposit(amount);


			startField.setEnabled(false);
			setBalanceButton.setEnabled(false);
			withdrawButton.setEnabled(true);
			depositButton.setEnabled(true);
			balanceLabel.setText(String.format("Balance: $%.2f", account.getBalance()));
			return;
		}

		try {
			amount = Double.parseDouble(textField.getText());
		} catch (NumberFormatException ex) {
			balanceLabel.setText("Please enter a valid number");
			return;
		}

		if (e.getSource() == withdrawButton) {
			account.withdrawal(amount);
		} else if (e.getSource() == depositButton) {
			account.deposit(amount);
		}

		balanceLabel.setText(String.format("Balance: $%.2f", account.getBalance()));
		textField.setText("");
	}
	
	public static void main (String [] args) {
		BankAccount myBalance = new BankAccount("Jane", "Doe", 64091265);
		BankBalanceGUI myGUI = new BankBalanceGUI(myBalance);

		myGUI.show();

	}
}