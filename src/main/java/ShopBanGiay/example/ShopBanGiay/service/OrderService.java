package ShopBanGiay.example.ShopBanGiay.service;

import ShopBanGiay.example.ShopBanGiay.dto.CartItem;
import ShopBanGiay.example.ShopBanGiay.model.Order;
import ShopBanGiay.example.ShopBanGiay.model.OrderDetail;
import ShopBanGiay.example.ShopBanGiay.model.User;
import ShopBanGiay.example.ShopBanGiay.repository.OrderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDateTime;
import java.util.ArrayList;

@Service
@RequiredArgsConstructor
public class OrderService {
    private final OrderRepository orderRepository;

    @Transactional
    public Order placeOrder(User user, CartService cartService) {
        Order order = new Order();
        order.setUser(user);
        order.setOrderDate(LocalDateTime.now());
        order.setTotalAmount(cartService.getAmount());
        order.setOrderDetails(new ArrayList<>());

        for (CartItem item : cartService.getItems()) {
            OrderDetail detail = new OrderDetail();
            detail.setOrder(order);
            detail.setProduct(item.getProduct());
            detail.setQuantity(item.getQuantity());
            detail.setPrice(item.getProduct().getPrice());
            order.getOrderDetails().add(detail);
        }

        orderRepository.save(order);
        cartService.clear();
        return order;
    }
}
