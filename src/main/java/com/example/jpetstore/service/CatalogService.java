package com.example.jpetstore.service;

import com.example.jpetstore.dao.CategoryDao;
import com.example.jpetstore.dao.ItemDao;
import com.example.jpetstore.dao.ProductDao;
import com.example.jpetstore.entity.Category;
import com.example.jpetstore.entity.Item;
import com.example.jpetstore.entity.Product;

import java.util.ArrayList;
import java.util.List;

public class CatalogService {
    private final CategoryDao categoryDao = new CategoryDao();
    private final ProductDao productDao = new ProductDao();
    private final ItemDao itemDao = new ItemDao();

    public List<Category> listCategories() {
        return categoryDao.findAll();
    }

    public List<Product> listProductsByCategory(String categoryId) {
        return productDao.findByCategoryId(categoryId);
    }

    public Product getProduct(String productId) {
        return productDao.findById(productId);
    }

    public List<Item> listItemsByProduct(String productId) {
        return itemDao.findByProductId(productId);
    }

    public Item getItem(String itemId) {
        return itemDao.findById(itemId);
    }

    public SearchResult search(String q) {
        SearchResult r = new SearchResult();
        r.setProducts(productDao.searchByName(q));
        r.setItems(itemDao.searchByName(q));
        return r;
    }

    public List<String> autocompleteProductNames(String q, int limit) {
        if (q == null) {
            q = "";
        }
        List<Product> results = productDao.searchByName(q);
        List<String> names = new ArrayList<>();
        for (Product product : results) {
            String name = product.getName();
            if (name == null || name.isBlank()) {
                continue;
            }
            if (!names.contains(name)) {
                names.add(name);
            }
            if (names.size() >= limit) {
                break;
            }
        }
        return names;
    }

    public static class SearchResult {
        private List<Product> products;
        private List<Item> items;

        public List<Product> getProducts() {
            return products;
        }

        public void setProducts(List<Product> products) {
            this.products = products;
        }

        public List<Item> getItems() {
            return items;
        }

        public void setItems(List<Item> items) {
            this.items = items;
        }
    }
}
