package controller;

import java.util.List;

import dao.ProductDAO;
import model.Product;

public class ProductController {

	ProductDAO dao = new ProductDAO();

	public List<Product> getAll() {
		return dao.getAll();
	}

	public boolean add(Product p) {
		return dao.insert(p);
	}

	public boolean update(Product p) {
		return dao.update(p);
	}

	public boolean delete(int id) {
		return dao.delete(id);
	}

	public List<Product> search(String key) {
		return dao.search(key);
	}
}