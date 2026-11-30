import java.awt.BorderLayout;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Scanner;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;


public class BankBalanceGUI implements ActionListener  {

	private JFrame frame;
	private JPanel panel;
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
		amountLabel = new JLabel("Amount");
		
		
		
		textField = new JTextField(10);
		withdrawButton = new JButton("Withdraw");
		depositButton = new JButton("Deposit");
		balanceLabel = new JLabel(account.getBalance());
		
		/*
		button.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				System.out.println("Clicked!");
			}
		});
		*/		
		
		withdrawButton.addActionListener(this);
		depositButton.addActionListener(this);
		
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

		try {
			amount = Double.parseDouble(textField.getText());
		} catch (NumberFormatException ex) {
			balanceLabel.setText("Please enter a valid number");
			return;
		}

		if (e.getSource() == withdrawButton) {
			System.out.println(account.withdrawal(amount));
		} else if (e.getSource() == depositButton) {
			System.out.println(account.deposit(amount));
		}

		balanceLabel.setText(account.getBalance());
		textField.setText("");
	}
	
	public static void main (String [] args) {
		double accountBalance;

		System.out.print("Enter Bank Balance: $" );
		Scanner scnr = new Scanner(System.in);

		accountBalance = scnr.nextDouble();
		scnr.close();

		BankAccount myBalance = new BankAccount("Jane", "Doe", 64091265);
		myBalance.balance = accountBalance;
		BankBalanceGUI myGUI = new BankBalanceGUI(myBalance);

		myGUI.show();

	}
}