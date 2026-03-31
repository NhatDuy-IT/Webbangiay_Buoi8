package ShopBanGiay.example.ShopBanGiay.controller;

import ShopBanGiay.example.ShopBanGiay.model.Order;
import ShopBanGiay.example.ShopBanGiay.model.User;
import ShopBanGiay.example.ShopBanGiay.repository.UserRepository;
import ShopBanGiay.example.ShopBanGiay.service.CartService;
import ShopBanGiay.example.ShopBanGiay.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;
    private final CartService cartService;
    private final UserRepository userRepository;

    @GetMapping("/checkout")
    public String checkoutPage(Model model) {
        if (cartService.getItems().isEmpty()) {
            return "redirect:/";
        }
        model.addAttribute("cartItems", cartService.getItems());
        model.addAttribute("totalAmount", cartService.getAmount());
        return "checkout";
    }

    @PostMapping("/checkout")
    public String placeOrder(Model model) {
        if (cartService.getItems().isEmpty()) {
            return "redirect:/";
        }

        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String currentUsername = authentication.getName();
        User currentUser = userRepository.findByUsername(currentUsername).orElse(null);

        if (currentUser != null) {
            Order order = orderService.placeOrder(currentUser, cartService);
            model.addAttribute("order", order);
            return "order-success";
        }
        
        return "redirect:/login";
    }
}
