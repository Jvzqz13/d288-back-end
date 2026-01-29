package d288_com.example.demo.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "carts")
@Getter
@Setter

public class Cart {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "cart_id")
    private Long id;

    @Column(name = "order_tracking_number")
    private String orderTrackingNumber;

    @JsonProperty("package_price")
    @Column(name= "package_price")
    private BigDecimal packagePrice;

    @JsonProperty("party_size")
    @Column(name= "party_size")
    private int partySize;

    @Enumerated(EnumType.STRING)
    private StatusType status;

    @CreationTimestamp
    @JsonProperty("create_date")
    @Column(name="create_date")
    private LocalDateTime createDate;

    @UpdateTimestamp
    @JsonProperty("last_update")
    @Column(name="last_update")
    private LocalDateTime lastUpdate;

    @ManyToOne(fetch = FetchType.LAZY)
    @JsonIgnore
    @JoinColumn(name="customer_id")
    private Customer customer;

    @OneToMany(mappedBy = "cart", fetch = FetchType.LAZY, cascade = CascadeType.ALL)
    private Set<CartItem> cartItems = new HashSet<>();

    public Cart (){}

    public Cart(String orderTrackingNumber, BigDecimal packagePrice, int partySize, StatusType status, Customer customer){
        this.orderTrackingNumber = orderTrackingNumber;
        this.packagePrice = packagePrice;
        this.partySize = partySize;
        this.status = status;
        this.customer = customer;
    }

    public void add(CartItem item){
        if (item != null){
            if (cartItems == null) cartItems = new HashSet<>();

            cartItems.add(item);
            item.setCart(this);
        }
    }

}
