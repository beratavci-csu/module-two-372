
import java.awt.BorderLayout;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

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
	
	public BankBalanceGUI () {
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
		label = new JLabel("Enter Your Name");
		textField = new JTextField(20);
		button = new JButton("Save");
		
		panel.add(label);
		panel.add(textField);
		panel.add(button);
		
		frame.add(panel, BorderLayout.CENTER);
		
	}
	public void show() {
		this.frame.setVisible(true);
	}
}
