package d288_com.example.demo.services;

import d288_com.example.demo.entities.Cart;
import d288_com.example.demo.entities.CartItem;
import d288_com.example.demo.entities.Customer;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.util.Set;


@Getter
@Setter
public class Purchase {

    @NotNull @Valid
    private Customer customer;

    @NotNull @Valid
    private Cart cart;

    @NotEmpty  @Valid
    private Set<CartItem> cartItems;

    public Purchase(){}
}
