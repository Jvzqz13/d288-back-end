package d288_com.example.demo.entities;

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
@Getter
@Setter

public class Cart {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String orderTrackingNumber;

    @Column(name= "package_price")
    private BigDecimal packagePrice;

    @Column(name= "party_size")
    private int partySize;

    @Enumerated(EnumType.STRING)
    private StatusType status;

    @CreationTimestamp
    @Column(name="create_date")
    private LocalDateTime createDate;

    @UpdateTimestamp
    @Column(name="last_update")
    private LocalDateTime lastUpdate;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name="customer_id")
    private Customer customer;

    @OneToMany(mappedBy = "cart", fetch = FetchType.LAZY)
    private Set<CartItem> cartItems = new HashSet<>();

    public Cart (){}

    public Cart(String orderTrackingNumber, BigDecimal packagePrice, int partySize, StatusType status, Customer customer){
        this.orderTrackingNumber = orderTrackingNumber;
        this.packagePrice = packagePrice;
        this.partySize = partySize;
        this.status = status;
        this.customer = customer;
    }

}
