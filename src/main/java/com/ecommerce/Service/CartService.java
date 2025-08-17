package com.ecommerce.Service;

import com.ecommerce.Exeption.ResourceNotFound;
import com.ecommerce.Model.Cart;
import com.ecommerce.Model.User;
import com.ecommerce.Repository.CartRepository;
import com.ecommerce.Repository.ProductRepository;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

@Service
public class CartService {
    private final CartRepository cartRepository;
    private final ProductRepository productRepository;

    public CartService(CartRepository cartRepository, ProductRepository productRepository) {
        this.cartRepository = cartRepository;
        this.productRepository = productRepository;
    }

    public Cart addProductToCart(int product_id) {
        User user = getCurrentUser();
        if(user.getCart() == null){
            Cart cart = new Cart();
            cart.setUser(user);
            cartRepository.save(cart);
            user.setCart(cart);
        }
        Cart cart = user.getCart();
        cart.getProducts().add(productRepository
                .findById(product_id)
                .orElseThrow(() -> new ResourceNotFound("Product Not Found")));
        return cartRepository.save(cart);
    }
    public Cart getCart(){
        User user = getCurrentUser();
        if(user.getCart() == null){
            Cart cart = new Cart();
            cart.setUser(user);
            cartRepository.save(cart);
            user.setCart(cart);
        }
        return user.getCart();
    }
    private User getCurrentUser() {
        return (User) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
    }
}