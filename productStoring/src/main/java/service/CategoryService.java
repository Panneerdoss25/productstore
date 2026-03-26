package service;


import dao.CategoryDAO;
import entity.Category;

public class CategoryService {

    CategoryDAO dao = new CategoryDAO();

    public void add(Category c) {
        dao.addCategory(c);
    }

    public void view() {
        dao.viewCategories();
    }

    public void update(int id, String name) {
        dao.updateCategory(id, name);
    }

    public void delete(int id) {
        dao.deleteCategory(id);
    }
}