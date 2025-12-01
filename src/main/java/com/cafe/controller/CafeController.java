package com.cafe.controller;

import com.cafe.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
@RequiredArgsConstructor
public class CafeController {

    private final ProductService productService;

    @GetMapping("/")
    public String orderPage(Model model) {
        model.addAttribute("products", productService.getAllProducts());
        return "order";
    }

    @GetMapping("/order/{id}")
    public String orderForm(@org.springframework.web.bind.annotation.PathVariable Long id, Model model) {
        model.addAttribute("product", productService.getProduct(id));
        return "order-form";
    }

    @org.springframework.web.bind.annotation.PostMapping("/cart/add")
    public String addToCart(@org.springframework.web.bind.annotation.RequestParam Long productId,
            @org.springframework.web.bind.annotation.RequestParam int quantity,
            jakarta.servlet.http.HttpSession session) {

        java.util.List<com.cafe.dto.CartItem> cart = (java.util.List<com.cafe.dto.CartItem>) session
                .getAttribute("cart");
        if (cart == null) {
            cart = new java.util.ArrayList<>();
            session.setAttribute("cart", cart);
        }

        com.cafe.entity.Product product = productService.getProduct(productId);

        // Check if product already exists in cart
        java.util.Optional<com.cafe.dto.CartItem> existingItem = cart.stream()
                .filter(item -> item.getProduct().getId().equals(productId))
                .findFirst();

        if (existingItem.isPresent()) {
            com.cafe.dto.CartItem item = existingItem.get();
            item.setQuantity(item.getQuantity() + quantity);
        } else {
            cart.add(new com.cafe.dto.CartItem(product, quantity));
        }

        return "redirect:/cart";
    }

    @GetMapping("/cart")
    public String viewCart(Model model, jakarta.servlet.http.HttpSession session) {
        java.util.List<com.cafe.dto.CartItem> cart = (java.util.List<com.cafe.dto.CartItem>) session
                .getAttribute("cart");
        if (cart == null) {
            cart = new java.util.ArrayList<>();
        }

        int totalPrice = cart.stream().mapToInt(item -> item.getProduct().getPrice() * item.getQuantity()).sum();

        model.addAttribute("cartItems", cart);
        model.addAttribute("totalPrice", totalPrice);
        return "cart";
    }

    @GetMapping("/checkout")
    public String checkoutForm(Model model, jakarta.servlet.http.HttpSession session) {
        java.util.List<com.cafe.dto.CartItem> cart = (java.util.List<com.cafe.dto.CartItem>) session
                .getAttribute("cart");
        if (cart == null || cart.isEmpty()) {
            return "redirect:/cart";
        }

        int totalPrice = cart.stream().mapToInt(item -> item.getProduct().getPrice() * item.getQuantity()).sum();

        model.addAttribute("cartItems", cart);
        model.addAttribute("totalPrice", totalPrice);
        return "checkout";
    }

    @org.springframework.web.bind.annotation.PostMapping("/order/place")
    public String placeOrder(@org.springframework.web.bind.annotation.RequestParam String name,
            @org.springframework.web.bind.annotation.RequestParam String address,
            @org.springframework.web.bind.annotation.RequestParam String phone,
            jakarta.servlet.http.HttpSession session,
            org.springframework.web.servlet.mvc.support.RedirectAttributes redirectAttributes) {

        session.removeAttribute("cart");
        redirectAttributes.addFlashAttribute("message", "주문이 완료되었습니다! (주문자: " + name + ")");
        return "redirect:/";
    }
}
