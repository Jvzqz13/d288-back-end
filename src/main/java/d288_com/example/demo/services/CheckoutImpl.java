package d288_com.example.demo.services;

import d288_com.example.demo.dao.CustomerRepository;
import d288_com.example.demo.entities.Cart;
import d288_com.example.demo.entities.CartItem;
import d288_com.example.demo.entities.Customer;
import org.springframework.stereotype.Service;

import java.util.Set;
import java.util.UUID;

import static d288_com.example.demo.entities.StatusType.*;

@Service
public class CheckoutImpl implements CheckoutService {

    private CustomerRepository customerRepository;

    public CheckoutImpl(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    @Override
    public PurchaseResponse placeOrder(Purchase purchase) {

        // retrieve the order info from dto
        Cart cart = purchase.getCart();
        cart.setId(null);

         // generate tracking number
        String orderTrackingNumber = generateOrderTrackingNumber();
        cart.setOrderTrackingNumber(orderTrackingNumber);
        // setting status to ordered
        cart.setStatus(ordered);

        // populate order with cartItems
        Set<CartItem> cartItems = purchase.getCartItems();
        for (CartItem item : cartItems) {
            item.setId(null);
            cart.add(item);
        }

        // populate order with customer order
        Customer customer = purchase.getCustomer();
        customer.addCart(cart);

        // save to the database
        customerRepository.save(customer);

        // return a response

        return new PurchaseResponse(orderTrackingNumber);
    }

    private String generateOrderTrackingNumber() {
        // generates UUID
        return UUID.randomUUID().toString();
    }
}
