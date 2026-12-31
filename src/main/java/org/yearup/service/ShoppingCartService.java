package org.yearup.service;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import org.yearup.models.CartItem;
import org.yearup.models.Product;
import org.yearup.models.ShoppingCart;
import org.yearup.models.ShoppingCartItem;
import org.yearup.repository.ShoppingCartRepository;

import java.util.List;

@Service
public class ShoppingCartService
{
    private final ShoppingCartRepository shoppingCartRepository;
    private final ProductService productService;

    public ShoppingCartService(ShoppingCartRepository shoppingCartRepository, ProductService productService)
    {
        this.shoppingCartRepository = shoppingCartRepository;
        this.productService = productService;
    }

    public ShoppingCart getByUserId(int userId)
    {
        // Finds the user's cart records
        List<CartItem> cartItems = shoppingCartRepository.findByUserId(userId);

        // Create a new cart for items
        ShoppingCart shoppingCart = new ShoppingCart();

        // Find product through cart item's product id
        for (CartItem cartItem : cartItems) {

            // Find the product using the cartItem's product ID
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

    public void addProduct(int userId, int productId) {
        // Check if the Product exists
        Product product = productService.getById(productId);

        if (product == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "There is no Product with ID " + productId);
        }

        // Find the product in the user's cart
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
        // Save the increase in quantity or changes to cartItem
        shoppingCartRepository.save(existingItem);
    }

    public void updateProduct(int userId, int productId, int quantity) {
        if (quantity < 1) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Quantity must be 1 or more");
        }
        // Find the product from the specific user
        CartItem existingItem = shoppingCartRepository.findByUserIdAndProductId(userId,productId);

        if (existingItem == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Product doesn't exist in user's cart");
        }
        // Update the quantity
        existingItem.setQuantity(quantity);
        shoppingCartRepository.save(existingItem);
    }

    @Transactional
    public ShoppingCart clearCart(int userId) {
        shoppingCartRepository.deleteByUserId(userId);
        return new ShoppingCart();
    }
}
