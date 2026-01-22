package view;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.util.List;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.table.DefaultTableModel;

import controller.ProductController;
import model.Product;

public class MainForm extends JFrame {

	private static final long serialVersionUID = 1L;

	ProductController controller = new ProductController();
	DefaultTableModel model;
	JTable table;

	JTextField txtId = new JTextField();
	JTextField txtName = new JTextField();
	JTextField txtCategory = new JTextField();
	JTextField txtPrice = new JTextField();
	JTextField txtQuantity = new JTextField();
	JTextArea txtDesc = new JTextArea(3, 15);

	JTextField txtSearch = new JTextField(15);
	JLabel lblStatus = new JLabel(" ");

	public MainForm() {
		setTitle("Quản lý đồ gia dụng");
		setSize(950, 520);
		setLocationRelativeTo(null);
		setDefaultCloseOperation(EXIT_ON_CLOSE);
		setLayout(new BorderLayout(5, 5));

		add(createTopPanel(), BorderLayout.NORTH);
		add(createTablePanel(), BorderLayout.CENTER);
		add(createRightPanel(), BorderLayout.EAST);
		add(createStatusBar(), BorderLayout.SOUTH);

		loadTable(controller.getAll());

		registerEvents();
	}

	// ================= UI PANELS =================

	private JPanel createTopPanel() {
		JPanel top = new JPanel();
		top.add(new JLabel("Tìm theo tên:"));
		top.add(txtSearch);

		JButton btnSearch = new JButton("Tìm");
		JButton btnReload = new JButton("Làm mới");

		top.add(btnSearch);
		top.add(btnReload);

		btnSearch.addActionListener(e -> loadTable(controller.search(txtSearch.getText().trim())));

		btnReload.addActionListener(e -> {
			txtSearch.setText("");
			loadTable(controller.getAll());
		});

		return top;
	}

	private JScrollPane createTablePanel() {
		model = new DefaultTableModel(new String[] { "ID", "Tên", "Loại", "Giá", "SL", "Mô tả" }, 0) {
			@Override
			public boolean isCellEditable(int r, int c) {
				return false; // khóa edit trực tiếp
			}
		};

		table = new JTable(model);
		table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

		return new JScrollPane(table);
	}

	private JPanel createRightPanel() {
		JPanel form = new JPanel(new GridLayout(6, 2, 6, 6));
		form.setBorder(BorderFactory.createTitledBorder("Thông tin sản phẩm"));

		txtId.setEditable(false);

		form.add(new JLabel("ID"));
		form.add(txtId);

		form.add(new JLabel("Tên"));
		form.add(txtName);

		form.add(new JLabel("Loại"));
		form.add(txtCategory);

		form.add(new JLabel("Giá"));
		form.add(txtPrice);

		form.add(new JLabel("Số lượng"));
		form.add(txtQuantity);

		form.add(new JLabel("Mô tả"));
		form.add(new JScrollPane(txtDesc));

		JPanel buttons = new JPanel();
		JButton btnAdd = new JButton("Thêm");
		JButton btnUpdate = new JButton("Sửa");
		JButton btnDelete = new JButton("Xóa");
		JButton btnClear = new JButton("Clear");

		buttons.add(btnAdd);
		buttons.add(btnUpdate);
		buttons.add(btnDelete);
		buttons.add(btnClear);

		btnAdd.addActionListener(e -> addProduct());
		btnUpdate.addActionListener(e -> updateProduct());
		btnDelete.addActionListener(e -> deleteProduct());
		btnClear.addActionListener(e -> clearForm());

		JPanel right = new JPanel(new BorderLayout(5, 5));
		right.add(form, BorderLayout.CENTER);
		right.add(buttons, BorderLayout.SOUTH);

		return right;
	}

	private JPanel createStatusBar() {
		JPanel status = new JPanel(new FlowLayout(FlowLayout.LEFT));
		status.add(lblStatus);
		return status;
	}

	// ================= LOGIC =================

	private void loadTable(List<Product> list) {
		model.setRowCount(0);
		for (Product p : list) {
			model.addRow(new Object[] { p.getId(), p.getName(), p.getCategory(), p.getPrice(), p.getQuantity(),
					p.getDescription() });
		}
		lblStatus.setText("Tổng sản phẩm: " + list.size());
	}

	private void registerEvents() {
		table.getSelectionModel().addListSelectionListener(e -> fillForm());
	}

	private void fillForm() {
		int r = table.getSelectedRow();
		if (r >= 0) {
			txtId.setText(model.getValueAt(r, 0).toString());
			txtName.setText(model.getValueAt(r, 1).toString());
			txtCategory.setText(model.getValueAt(r, 2).toString());
			txtPrice.setText(model.getValueAt(r, 3).toString());
			txtQuantity.setText(model.getValueAt(r, 4).toString());
			txtDesc.setText(model.getValueAt(r, 5).toString());
		}
	}

	private void addProduct() {
		try {
			Product p = readForm();
			controller.add(p);
			loadTable(controller.getAll());
			JOptionPane.showMessageDialog(this, "Thêm sản phẩm thành công");
			clearForm();
		} catch (Exception ex) {
			showError(ex.getMessage());
		}
	}

	private void updateProduct() {
		if (txtId.getText().isEmpty()) {
			showError("Vui lòng chọn sản phẩm để sửa");
			return;
		}

		try {
			Product p = readForm();
			p.setId(Integer.parseInt(txtId.getText()));
			controller.update(p);
			loadTable(controller.getAll());
			JOptionPane.showMessageDialog(this, "Cập nhật thành công");
		} catch (Exception ex) {
			showError(ex.getMessage());
		}
	}

	private void deleteProduct() {
		if (txtId.getText().isEmpty()) {
			showError("Vui lòng chọn sản phẩm để xóa");
			return;
		}

		int c = JOptionPane.showConfirmDialog(this, "Bạn có chắc muốn xóa sản phẩm này?", "Xác nhận",
				JOptionPane.YES_NO_OPTION);

		if (c == JOptionPane.YES_OPTION) {
			controller.delete(Integer.parseInt(txtId.getText()));
			loadTable(controller.getAll());
			clearForm();
		}
	}

	private Product readForm() throws Exception {
		String name = txtName.getText().trim();
		String category = txtCategory.getText().trim();

		if (name.isEmpty() || category.isEmpty()) {
			throw new Exception("Tên và loại không được để trống");
		}

		try {
			double price = Double.parseDouble(txtPrice.getText().trim());
			int quantity = Integer.parseInt(txtQuantity.getText().trim());
			String desc = txtDesc.getText().trim();

			return new Product(name, category, price, quantity, desc);
		} catch (NumberFormatException e) {
			throw new Exception("Giá và số lượng phải là số");
		}
	}

	private void clearForm() {
		txtId.setText("");
		txtName.setText("");
		txtCategory.setText("");
		txtPrice.setText("");
		txtQuantity.setText("");
		txtDesc.setText("");
		table.clearSelection();
	}

	private void showError(String msg) {
		JOptionPane.showMessageDialog(this, msg, "Lỗi", JOptionPane.ERROR_MESSAGE);
	}
}