package ShopBanGiay.example.ShopBanGiay.service;

import ShopBanGiay.example.ShopBanGiay.dto.CartItem;
import ShopBanGiay.example.ShopBanGiay.model.Product;
import org.springframework.stereotype.Service;
import org.springframework.web.context.annotation.SessionScope;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

@Service
@SessionScope
public class CartService {
    private Map<Long, CartItem> cart = new HashMap<>();

    public void add(Product product, int quantity) {
        CartItem item = cart.get(product.getId());
        if (item == null) {
            cart.put(product.getId(), new CartItem(product, quantity));
        } else {
            item.setQuantity(item.getQuantity() + quantity);
        }
    }

    public void remove(Long productId) {
        cart.remove(productId);
    }

    public void updateQuantity(Long productId, int quantity) {
        CartItem item = cart.get(productId);
        if (item != null) {
            if (quantity <= 0) {
                cart.remove(productId);
            } else {
                item.setQuantity(quantity);
            }
        }
    }

    public void clear() {
        cart.clear();
    }

    public Collection<CartItem> getItems() {
        return cart.values();
    }

    public int getCount() {
        return cart.values().stream().mapToInt(CartItem::getQuantity).sum();
    }

    public double getAmount() {
        return cart.values().stream().mapToDouble(CartItem::getTotalPrice).sum();
    }
}
