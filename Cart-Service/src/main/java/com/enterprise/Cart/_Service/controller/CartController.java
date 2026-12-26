package com.enterprise.Cart._Service.controller;

import com.enterprise.Cart._Service.dto.AddProductToCart;
import com.enterprise.Cart._Service.dto.UpdateQuantityDto;
import com.enterprise.Cart._Service.dto.ViewCartItemsDto;
import com.enterprise.Cart._Service.model.ApiResponse;
import com.enterprise.Cart._Service.service.CartService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api")
public class CartController {
    private final CartService cartService;

    @PostMapping("/cart/items")
    public ResponseEntity<ApiResponse<AddProductToCart>> addProductItemToCart(@RequestBody AddProductToCart addProductToCart) {
        AddProductToCart cartProducts = cartService.addProductItemToCart(addProductToCart);
        ApiResponse<AddProductToCart> response = new ApiResponse<>(HttpStatus.CREATED.value(), "successfully add", cartProducts);
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @GetMapping("/cart/{cartId}")
    public ResponseEntity<ApiResponse<ViewCartItemsDto>> viewCart(@PathVariable Long cartId) {
        ViewCartItemsDto cartItems = cartService.viewCart(cartId);
        ApiResponse<ViewCartItemsDto> response =
                new ApiResponse<>(HttpStatus.OK.value(), "retrieve cart item successfully", cartItems);
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @PutMapping("/cart/items/{productId}")
    public ResponseEntity<ApiResponse<ViewCartItemsDto>> updateCartItemQuantity(@PathVariable Long productId, @RequestBody UpdateQuantityDto updateQuantityDto) {
        ViewCartItemsDto updatedQuantity = cartService.updateCartItemQuantity(productId, updateQuantityDto);
        ApiResponse<ViewCartItemsDto> response = new ApiResponse<>(HttpStatus.OK.value(), "successfully update quantity", updatedQuantity);
        return ResponseEntity.status(HttpStatus.OK).body(response);


    }

    @DeleteMapping("/cart/items/{productId}")
    public ResponseEntity<ApiResponse<String>> deleteTheCartItem(@PathVariable Long productId) {
        String deleteTheProduct = cartService.deleteTheCartItem(productId);
        ApiResponse<String> response = new ApiResponse<>(HttpStatus.OK.value(), "Delete successfully", deleteTheProduct);
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @DeleteMapping("/cart/{cartId}")
    public ResponseEntity<ApiResponse<String>> deleteTheCart(@PathVariable Long cartId) {
        String deleteCart = cartService.deleteTheCart(cartId);
        ApiResponse<String> response = new ApiResponse<>(HttpStatus.OK.value(), "Delete successfully",deleteCart);
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }


}
