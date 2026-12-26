package com.enterprise.Cart._Service.service;

import com.enterprise.Cart._Service.client.ProductClient;
import com.enterprise.Cart._Service.dto.*;
import com.enterprise.Cart._Service.entity.Cart;
import com.enterprise.Cart._Service.entity.CartItem;
import com.enterprise.Cart._Service.exception.CartNotFoundException;
import com.enterprise.Cart._Service.exception.ProductNotFroundException;
import com.enterprise.Cart._Service.repo.CartItemRepo;
import com.enterprise.Cart._Service.repo.CartRepo;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import tools.jackson.databind.ObjectMapper;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class CartServiceImpl implements CartService {
    private final ProductClient productClient;
    private final CartRepo cartRepo;
    private final CartItemRepo cartItemRepo;

    BigDecimal total = BigDecimal.ZERO;
    List<ViewProductResponseDto> list = new ArrayList<>();

    @Override
    public AddProductToCart addProductItemToCart(AddProductToCart addProductToCart) {
        ProductResponseDto productById = productClient.getProductById(addProductToCart.getProductId());
        if (productById.getQuantity() >= addProductToCart.getQuantity()) {
            Optional<Cart> optionalCart = cartRepo.findByUserId(addProductToCart.getUserId());

            // 1. No Cart present for the user

            if (optionalCart.isEmpty()) {
                // create new Cart
                Cart cart = Cart.builder()
                        .userId(addProductToCart.getUserId())
                        .created_at(LocalDateTime.now())
                        .updated_at(null)
                        .build();
                cartRepo.save(cart);

                // check product quantity is available or not

                if (productById != null) {
                    // create new CartItem
                    CartItem newCartItem = CartItem.builder()
                            .cart(cart)
                            .productId(addProductToCart.getProductId())
                            .quantity(addProductToCart.getQuantity())
                            .created_at(LocalDateTime.now())
                            .updated_at(null)
                            .build();
                    CartItem productToCart = cartItemRepo.save(newCartItem);

                    // return response
                    return getAddProductToCartResponse(productToCart, addProductToCart);
                } else {
                    throw new ProductNotFroundException("Product not found");
                }
            } else {
                Cart existsCart = optionalCart.get();
                // 2. Cart already exists for the user

                // check if Cart Item exist or not
                List<CartItem> cartItems = existsCart.getCartItems();
                Optional<CartItem> optionalCartItem = cartItems.stream().filter(element ->
                        element.getProductId().equals(addProductToCart.getProductId())).findAny();
                // i. Cart Item doesn't exist for the given product
                if (optionalCartItem.isEmpty()) {
                    // Create new Cart Item
                    CartItem createCartItem = CartItem.builder()
                            .cart(existsCart)
                            .productId(addProductToCart.getProductId())
                            .quantity(addProductToCart.getQuantity())
                            .created_at(LocalDateTime.now())
                            .updated_at(null)
                            .build();
                    cartItemRepo.save(createCartItem);
                    // return response
                    return getAddProductToCartResponse(createCartItem, addProductToCart);

                } else {
                    // ii. Cart Item exist for the given product
                    CartItem cartItem = cartItemRepo.findByProductId(addProductToCart.getProductId());
                    // add the requested quantity to the existing quantity
                    cartItem.setQuantity(addProductToCart.getQuantity() + cartItem.getQuantity());
                    cartItemRepo.save(cartItem);
                    //return response
                    return getAddProductToCartResponse(cartItem, addProductToCart);
                }

            }

        } else {
            throw new ProductNotFroundException("Insufficient quantity");
        }
    }

    @Override
    public ViewCartItemsDto viewCart(Long cartId) {
        Cart cart = cartRepo.findById(cartId).orElseThrow(() -> new CartNotFoundException("cart not found"));
        List<CartItem> cartItems = cart.getCartItems();
        BigDecimal totalAmount = BigDecimal.ZERO;
        List<ViewProductResponseDto> list = new ArrayList<>();
        for (CartItem element : cartItems) {
            ViewProductResponseDto productFromProductService = getProductFromProductService(element.getProductId());
            BigDecimal subtotal = productFromProductService.getPrice()
                    .multiply(BigDecimal.valueOf(element.getQuantity()));
            totalAmount = totalAmount.add(subtotal);
            ViewProductResponseDto singleCartItem = ViewProductResponseDto.builder()
                    .id(productFromProductService.getId())
                    .name(productFromProductService.getName())
                    .quantity(element.getQuantity())
                    .price(productFromProductService.getPrice())
                    .lineSubtotal(subtotal)
                    .stockStatus(productFromProductService.getStockStatus())
                    .build();
            list.add(singleCartItem);

        }
        ViewCartItemsDto cartItem = ViewCartItemsDto.builder()
                .cartId(cart.getId())
                .items(list)
                .totalAmount(totalAmount)
                .build();
        return cartItem;
    }


    @Override
    public ViewCartItemsDto updateCartItemQuantity(Long productId, UpdateQuantityDto updateQuantityDto) {
        //find out the product to update quantity
        ViewProductResponseDto productFromProductService = productClient.getProductId(productId);
        // from productid find cartItem
        CartItem cartItemFetchFromRepo = cartItemRepo.findByProductId(productFromProductService.getId());
        // after that update the quantity of cartItem

        //find cart from cartItem id
        Cart cart = cartRepo.findById(cartItemFetchFromRepo.getCart().getId()).orElseThrow(() -> new CartNotFoundException("cart not found"));
        //cart item list
        List<CartItem> cartItemList = cart.getCartItems();
        //convert into required  Dto
        for (CartItem cartItem : cartItemList) {
            ViewProductResponseDto productDetails = productClient.getProductId(cartItem.getProductId());
            if (cartItem.getProductId().equals(productId)) {
                if (productDetails.getQuantity() >= updateQuantityDto.getQuantity()) {
                    cartItemFetchFromRepo.setQuantity(updateQuantityDto.getQuantity());
                    cartItemRepo.save(cartItemFetchFromRepo);
//                    BigDecimal subTotal = productDetails.getPrice()
//                            .multiply(BigDecimal.valueOf(cartItem.getQuantity()));
//                    total = total.add(subTotal);
//                    ViewProductResponseDto cartProduct = ViewProductResponseDto.builder()
//                            .id(productDetails.getId())
//                            .name(productDetails.getName())
//                            .quantity(cartItem.getQuantity())
//                            .price(productDetails.getPrice())
//                            .stockStatus(productDetails.getStockStatus())
//                            .lineSubtotal(subTotal)
//                            .build();
//
//                    list.add(cartProduct);
                    updateQuantity(productDetails, cartItem);
                } else {
                    throw new ProductNotFroundException("Insufficient quantity");
                }
            } else {
//                BigDecimal subTotal = productDetails.getPrice()
//                        .multiply(BigDecimal.valueOf(cartItem.getQuantity()));
//                total = total.add(subTotal);
//                ViewProductResponseDto cartProduct = ViewProductResponseDto.builder()
//                        .id(productDetails.getId())
//                        .name(productDetails.getName())
//                        .quantity(cartItem.getQuantity())
//                        .price(productDetails.getPrice())
//                        .stockStatus(productDetails.getStockStatus())
//                        .lineSubtotal(subTotal)
//                        .build();
//
//                list.add(cartProduct);
                updateQuantity(productDetails, cartItem);

            }
        }

        //convert into response DTO
        ViewCartItemsDto cartItems = ViewCartItemsDto.builder()
                .cartId(cart.getId())
                .items(list)
                .totalAmount(total)
                .build();
        return cartItems;
    }

    public ViewProductResponseDto updateQuantity(ViewProductResponseDto productDetails, CartItem cartItem) {
        BigDecimal subTotal = productDetails.getPrice()
                .multiply(BigDecimal.valueOf(cartItem.getQuantity()));
        total = total.add(subTotal);
        ViewProductResponseDto cartProduct = ViewProductResponseDto.builder()
                .id(productDetails.getId())
                .name(productDetails.getName())
                .quantity(cartItem.getQuantity())
                .price(productDetails.getPrice())
                .stockStatus(productDetails.getStockStatus())
                .lineSubtotal(subTotal)
                .build();

        list.add(cartProduct);
        return cartProduct;
    }

    @Override
    public String deleteTheCartItem(Long productId) {
        ViewProductResponseDto productFromProductService = productClient.getProductId(productId);
        if (productFromProductService != null) {
            CartItem cartItemById = cartItemRepo.findByProductId(productId);
            cartItemRepo.delete(cartItemById);
            return productFromProductService.getName() + " successfully deleted";

        } else {
            throw new ProductNotFroundException(" product not found ");
        }

    }

    @Override
    public String deleteTheCart(Long cartId) {
        Cart cart = cartRepo.findById(cartId).orElseThrow(() -> new CartNotFoundException("cart not found"));
        cartRepo.delete(cart);
        return cart.getUserId() + " Cart delete successfully";
    }


    public ViewProductResponseDto getProductFromProductService(Long productId) {
        ViewProductResponseDto productById = productClient.getProductId(productId);
        return productById;

    }


    public AddProductToCart getAddProductToCartResponse(CartItem cartItem, AddProductToCart addProductToCart) {
        return AddProductToCart.builder()
                .productId(cartItem.getProductId())
                .userId(addProductToCart.getUserId())
                .quantity(cartItem.getQuantity())
                .build();
    }


}

