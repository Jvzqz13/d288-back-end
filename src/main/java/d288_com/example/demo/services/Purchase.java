package d288_com.example.demo.services;

import d288_com.example.demo.entities.Cart;
import d288_com.example.demo.entities.CartItem;
import d288_com.example.demo.entities.Customer;
import lombok.Getter;
import lombok.Setter;

import java.util.Set;


@Getter
@Setter
public class Purchase {
    private Customer customer;
    private Cart cart;
    private Set<CartItem> cartItems;

    public Purchase(){}
}
