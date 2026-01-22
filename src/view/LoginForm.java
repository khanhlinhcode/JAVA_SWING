package view;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPasswordField;
import javax.swing.JTextField;

import dao.UserDAO;

public class LoginForm extends JFrame {

	private static final long serialVersionUID = 1L;
	JTextField txtUser = new JTextField();
	JPasswordField txtPass = new JPasswordField();

	public LoginForm() {
		setTitle("Đăng nhập");
		setSize(300, 200);
		setLayout(null);
		setLocationRelativeTo(null);
		setDefaultCloseOperation(EXIT_ON_CLOSE);

		add(new JLabel("User")).setBounds(30, 30, 80, 25);
		txtUser.setBounds(120, 30, 120, 25);
		add(txtUser);

		add(new JLabel("Pass")).setBounds(30, 70, 80, 25);
		txtPass.setBounds(120, 70, 120, 25);
		add(txtPass);

		JButton btn = new JButton("Đăng nhập");
		btn.setBounds(90, 120, 100, 30);
		add(btn);

		btn.addActionListener(e -> {
			if (new UserDAO().login(txtUser.getText(), new String(txtPass.getPassword()))) {
				new MainForm().setVisible(true);
				dispose();
			} else {
				JOptionPane.showMessageDialog(this, "Sai tài khoản");
			}
		});
	}
}