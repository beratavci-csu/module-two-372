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


public class BankBalanceGUI {

	private JFrame frame;
	private JPanel panel;
	private JLabel label;
	private JTextField textField;
	private JButton button;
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
		label = new JLabel("Amount");
		
		
		textField = new JTextField(20);
		withdrawButton = new JButton("Withdraw");
		depositButton = new JButton("Deposit");
		button = new JButton("Save");
		
		
		button.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				System.out.println("Clicked!");
			}
		});
				
		panel.add(label);
		panel.add(textField);
		panel.add(button);
		
		frame.add(panel, BorderLayout.CENTER);
		
	}
	public void show() {
		this.frame.setVisible(true);
	}
	
	
	
	public static void main (String [] args) {
		double accountBalance;

		System.out.println("Enter Bank Balance: " );
		Scanner scnr = new Scanner(System.in);

		accountBalance = scnr.nextDouble();
		scnr.close();

		BankAccount myBalance = new BankAccount("Jane", "Doe", 64091265);
		myBalance.balance = accountBalance;
		BankBalanceGUI myGUI = new BankBalanceGUI(myBalance);

		myGUI.show();

	}
}