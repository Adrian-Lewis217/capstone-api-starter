package org.yearup.service;

import org.springframework.stereotype.Service;
import org.yearup.models.CartItem;
import org.yearup.models.Product;
import org.yearup.models.ShoppingCart;
import org.yearup.models.ShoppingCartItem;
import org.yearup.repository.ShoppingCartRepository;

import java.util.List;

@Service
public class ShoppingCartService
{
    // a shopping cart is built from cart rows plus a product lookup for each row
    private final ShoppingCartRepository shoppingCartRepository;
    private final ProductService productService;

    public ShoppingCartService(ShoppingCartRepository shoppingCartRepository, ProductService productService)
    {
        this.shoppingCartRepository = shoppingCartRepository;
        this.productService = productService;
    }

    public ShoppingCart getByUserId(int userId)
    {
        // load the user's cart rows, look up each product, and build the ShoppingCart

        // Finds the user's cart records
        List<CartItem> cartItems = shoppingCartRepository.findByUserId(userId);

        // Create a new cart for items
        ShoppingCart shoppingCart = new ShoppingCart();

        // Find product through cart item's product id
        for (CartItem cartItem : cartItems) {

            // Save the value of each product
            Product product = productService.getById(cartItem.getProductId());

            // Check if product exists and continue loop even if empty
            if (product == null) {
                continue;
            }

            // Create an object for ShoppingCartItem
            ShoppingCartItem shoppingCartItem = new ShoppingCartItem();

            // Set the product and quantity then add to Shopping Cart
            shoppingCartItem.setProduct(product);
            shoppingCartItem.setQuantity(cartItem.getQuantity());
            shoppingCart.add(shoppingCartItem);

        }
        return shoppingCart;
    }

    // add additional methods here

    public CartItem addProduct(int userId, int productId) {
        CartItem existingItem = shoppingCartRepository.findByUserIdAndProductId(userId,productId);

        // If Item exist increase quantity, else create new item
        if (existingItem != null) {
            // Increase quantity
            existingItem.setQuantity(existingItem.getQuantity() + 1);
        } else {
            // Create CartItem
            CartItem cartItem = new CartItem();
            cartItem.setUserId(userId);
            cartItem.setProductId(productId);
            cartItem.setQuantity(1);

            // Assign the new cart
            existingItem = cartItem;
        }
        return shoppingCartRepository.save(existingItem);
    }

    public ShoppingCart updateProduct(int userId, int productId, int quantity) {
        // Find the product from the specific user
        // Change the product and quantity
        // Decline quantity less than 1
        // Return the updated cart
        return null;
    }

    public ShoppingCart clearCart(int userId) {
        return null;
    }
}
