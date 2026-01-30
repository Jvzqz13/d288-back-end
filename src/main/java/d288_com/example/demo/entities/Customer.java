package d288_com.example.demo.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "customers")
@Getter
@Setter

public class Customer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "customer_id")
    private Long id;

    @Column(name = "customer_first_name")
    @NotBlank
    private String firstName;

    @Column(name = "customer_last_name")
    @NotBlank
    private String lastName;

    @NotEmpty
    private String address;

    @JsonProperty("postal_code")
    @Column(name="postal_code")
    @NotEmpty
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
    @OneToMany(mappedBy = "customer", fetch = FetchType.LAZY, cascade = CascadeType.ALL)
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
        if (carts == null) return;
        carts.add(cart);
        cart.setCustomer(this);
    }
    public void removeCart(Cart cart) {
        carts.remove(cart);
        cart.setCustomer(null);
    }
}
