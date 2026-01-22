package view;

import java.awt.BorderLayout;
import java.awt.GridLayout;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;

import controller.ProductController;
import model.Product;

public class ProductForm extends JDialog {

	private static final long serialVersionUID = 1L;

	JTextField txtName = new JTextField();
	JTextField txtCategory = new JTextField();
	JTextField txtPrice = new JTextField();
	JTextField txtQuantity = new JTextField();
	JTextArea txtDesc = new JTextArea();

	JButton btnSave = new JButton("Lưu");
	JButton btnCancel = new JButton("Hủy");

	ProductController controller = new ProductController();
	Product editingProduct = null; // null = thêm, khác null = sửa

	// ===== CONSTRUCTOR CHO THÊM =====
	public ProductForm(JFrame parent) {
		this(parent, null);
	}

	// ===== CONSTRUCTOR CHO SỬA =====
	public ProductForm(JFrame parent, Product p) {
		super(parent, true);
		this.editingProduct = p;

		setTitle(p == null ? "Thêm sản phẩm" : "Sửa sản phẩm");
		setSize(400, 420);
		setLocationRelativeTo(parent);
		setLayout(new BorderLayout(10, 10));

		add(createForm(), BorderLayout.CENTER);
		add(createButtons(), BorderLayout.SOUTH);

		if (p != null)
			fillData(p);
	}

	// ===== FORM PANEL =====
	private JPanel createForm() {
		JPanel panel = new JPanel(new GridLayout(5, 2, 8, 8));
		panel.setBorder(BorderFactory.createEmptyBorder(15, 15, 5, 15));

		panel.add(new JLabel("Tên sản phẩm:"));
		panel.add(txtName);

		panel.add(new JLabel("Loại:"));
		panel.add(txtCategory);

		panel.add(new JLabel("Giá:"));
		panel.add(txtPrice);

		panel.add(new JLabel("Số lượng:"));
		panel.add(txtQuantity);

		panel.add(new JLabel("Mô tả:"));
		panel.add(new JScrollPane(txtDesc));

		return panel;
	}

	// ===== BUTTON PANEL =====
	private JPanel createButtons() {
		JPanel panel = new JPanel();
		panel.add(btnSave);
		panel.add(btnCancel);

		btnSave.addActionListener(e -> save());
		btnCancel.addActionListener(e -> dispose());

		return panel;
	}

	// ===== ĐỔ DỮ LIỆU KHI SỬA =====
	private void fillData(Product p) {
		txtName.setText(p.getName());
		txtCategory.setText(p.getCategory());
		txtPrice.setText(String.valueOf(p.getPrice()));
		txtQuantity.setText(String.valueOf(p.getQuantity()));
		txtDesc.setText(p.getDescription());
	}

	// ===== LƯU =====
	private void save() {
		try {
			String name = txtName.getText().trim();
			String category = txtCategory.getText().trim();
			double price = Double.parseDouble(txtPrice.getText().trim());
			int quantity = Integer.parseInt(txtQuantity.getText().trim());
			String desc = txtDesc.getText().trim();

			if (name.isEmpty() || category.isEmpty()) {
				JOptionPane.showMessageDialog(this, "Tên và loại không được để trống");
				return;
			}

			if (editingProduct == null) {
				// THÊM
				controller.add(new Product(name, category, price, quantity, desc));
				JOptionPane.showMessageDialog(this, "Thêm thành công");
			} else {
				// SỬA
				editingProduct.setName(name);
				editingProduct.setCategory(category);
				editingProduct.setPrice(price);
				editingProduct.setQuantity(quantity);
				editingProduct.setDescription(desc);
				controller.update(editingProduct);
				JOptionPane.showMessageDialog(this, "Cập nhật thành công");
			}

			dispose();

		} catch (NumberFormatException ex) {
			JOptionPane.showMessageDialog(this, "Giá và số lượng phải là số");
		}
	}
}