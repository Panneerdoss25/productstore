package service;


import dao.ProductDAO;
import entity.Product;

public class ProductService {

    ProductDAO dao = new ProductDAO();

    public void add(Product p) {
        dao.addProduct(p);
    }

    public void view() {
        dao.viewProducts();
    }

    public void update(Product p) {
        dao.updateProduct(p);
    }

    public void delete(int id) {
        dao.deleteProduct(id);
    }
}