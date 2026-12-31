package org.yearup.controllers;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.yearup.models.*;
import org.yearup.service.ShoppingCartService;
import org.yearup.service.UserService;

import java.security.Principal;

@RestController
@RequestMapping("/cart")
@CrossOrigin
@PreAuthorize("isAuthenticated()")
public class ShoppingCartController
{
    private final ShoppingCartService shoppingCartService;
    private final UserService userService;

    public ShoppingCartController(ShoppingCartService shoppingCartService, UserService userService) {
        this.shoppingCartService = shoppingCartService;
        this.userService = userService;
    }

    @GetMapping
    public ShoppingCart getCart(Principal principal)
    {
        // get the currently logged in username
        String userName = principal.getName();
        // find database user by username
        User user = userService.getByUserName(userName);
        int userId = user.getId();

        // use the shoppingCartService to get all items and return the user's cart
        return shoppingCartService.getByUserId(userId);
    }

    @PostMapping("/products/{productId}")
    public ResponseEntity<ShoppingCart> create(Principal principal,@PathVariable int productId){
        // get the currently logged in username
        String userName = principal.getName();
        // find database user by username
        User user = userService.getByUserName(userName);
        int userId = user.getId();

        // Add user's products to cart
        shoppingCartService.addProduct(userId,productId);
        ShoppingCart saved = shoppingCartService.getByUserId(userId);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    @PutMapping("/products/{productId}")
    public ShoppingCart update(Principal principal,@PathVariable int productId,@RequestBody ShoppingCartItem item) {
        // get the currently logged in username
        String userName = principal.getName();
        // find database user by username
        User user = userService.getByUserName(userName);
        int userId = user.getId();

        // Get the quantity
        int quantity = item.getQuantity();

        // Update the product quantity
        shoppingCartService.updateProduct(userId,productId,quantity);

        // Return the updated cart
        return shoppingCartService.getByUserId(userId);
    }

    @DeleteMapping
    public ResponseEntity<ShoppingCart> delete(Principal principal) {
        // get the currently logged in username
        String userName = principal.getName();
        // find database user by username
        User user = userService.getByUserName(userName);
        int userId = user.getId();

        // Clear products from user's cart
        ShoppingCart emptyCart = shoppingCartService.clearCart(userId);

        return ResponseEntity.ok(emptyCart);
    }
}
