package com.ecommerce.Controller;


import com.ecommerce.Model.Cart;
import com.ecommerce.Service.CartService;
import com.ecommerce.respone.ApiResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/cart")
public class CartController {
    private final CartService cartService;

    public CartController(CartService cartService) {
        this.cartService = cartService;
    }

    @PostMapping("/add-product/{id}")
    public ResponseEntity<ApiResponse> addProduct(@PathVariable int id){
        Cart cart = cartService.addProductToCart(id);
        return ResponseEntity.ok(new ApiResponse("Success",cart));
    }
    @GetMapping
    public ResponseEntity<ApiResponse> getCart(){
        Cart cart = cartService.getCart();
        return ResponseEntity.ok(new ApiResponse("Success",cart));
    }
}