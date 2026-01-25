package d288_com.example.demo.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

@Entity
@Getter
@Setter

public class Customer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String firstName;

    private String lastName;

    private String address;

    @Column(name="postal_code")
    private String postalCode;

    private String phone;

    @CreationTimestamp
    @Column(name="create_date")
    private LocalDateTime createDate;

    @UpdateTimestamp
    @Column(name="last_update")
    private LocalDateTime lastUpdate;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name="division_id")
    private Division division;

    @JsonIgnore
    @OneToMany(mappedBy = "customer", fetch = FetchType.LAZY)
    private Set<Cart> carts = new HashSet<>();

    public Customer() {}

    public Customer(String firstName, String lastName, String address, String postalCode, String phone, Division division) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.address = address;
        this.postalCode = postalCode;
        this.phone = phone;
        this.division = division;
    }

    public void addCart(Cart cart) {
        if (carts == null) {
            return;
        }
        carts.add(cart);
        cart.setCustomer(this);
    }
    public void removeCart(Cart cart) {
        carts.remove(cart);
        cart.setCustomer(null);
    }
}
