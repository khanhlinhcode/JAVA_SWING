package main;

import javax.swing.UIManager;

import view.LoginForm;

public class Main {
	public static void main(String[] args) {
		try {
			UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
		} catch (Exception e) {
		}

		new LoginForm().setVisible(true);
	}
}