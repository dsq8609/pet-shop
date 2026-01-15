package com.example.jpetstore.service;

import com.example.jpetstore.dao.CartDao;
import com.example.jpetstore.dao.ItemDao;
import com.example.jpetstore.entity.CartItem;
import com.example.jpetstore.entity.Item;

import java.math.BigDecimal;
import java.util.List;

public class CartService {
    private final CartDao cartDao = new CartDao();
    private final ItemDao itemDao = new ItemDao();

    public List<CartItem> getCart(String username) {
        return cartDao.findCartItems(username);
    }

    public void addToCart(String username, String itemId, int quantity) {
        if (quantity <= 0) {
            quantity = 1;
        }
        Item item = itemDao.findById(itemId);
        if (item == null) {
            throw new IllegalArgumentException("item not found: " + itemId);
        }
        BigDecimal unitPrice = item.getListPrice();

        int existing = 0;
        for (CartItem ci : cartDao.findCartItems(username)) {
            if (itemId.equals(ci.getItemId())) {
                existing = ci.getQuantity();
                break;
            }
        }
        cartDao.upsert(username, itemId, existing + quantity, unitPrice);
    }

    public void updateQuantity(String username, String itemId, int quantity) {
        if (quantity <= 0) {
            cartDao.remove(username, itemId);
            return;
        }
        Item item = itemDao.findById(itemId);
        if (item == null) {
            throw new IllegalArgumentException("item not found: " + itemId);
        }
        cartDao.upsert(username, itemId, quantity, item.getListPrice());
    }

    public void remove(String username, String itemId) {
        cartDao.remove(username, itemId);
    }

    public void clear(String username) {
        cartDao.clear(username);
    }
}
