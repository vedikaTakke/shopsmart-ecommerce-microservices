package com.enterprise.Cart._Service.service;

import com.enterprise.Cart._Service.dto.AddProductToCart;
import com.enterprise.Cart._Service.dto.UpdateQuantityDto;
import com.enterprise.Cart._Service.dto.ViewCartItemsDto;

import java.util.List;

public interface CartService {


    AddProductToCart addProductItemToCart(AddProductToCart addProductToCart);


    ViewCartItemsDto viewCart(Long cartId);

    ViewCartItemsDto updateCartItemQuantity(Long productId, UpdateQuantityDto updateQuantityDto);

    String deleteTheCartItem(Long productId);

    String deleteTheCart(Long cartId);
}
