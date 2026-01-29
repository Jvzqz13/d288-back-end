package d288_com.example.demo.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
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
@Table(name = "excursions")
@Getter
@Setter

public class Excursion {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "excursion_id")
    private Long id;

    @JsonProperty("excursion_title")
    @Column(name = "excursion_title")
    private String excursionTitle;

    @JsonProperty("excursion_price")
    @Column(name = "excursion_price")
    private BigDecimal excursionPrice;

    @JsonProperty("image_URL")
    @Column(name = "image_url")
    private String imageUrl;

    @JsonProperty("create_date")
    @Column(name = "create_date")
    @CreationTimestamp
    private LocalDateTime createDate;

    @JsonProperty("last_update")
    @Column(name = "last_update")
    @UpdateTimestamp
    private LocalDateTime lastUpdate;

    @JsonIgnore
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "vacation_id")
    private Vacation vacation;

    @JsonIgnore
    @ManyToMany(mappedBy = "excursions", fetch = FetchType.LAZY)
    private Set<CartItem> cartItems = new HashSet<>();

    public Excursion() {}

    public Excursion(String excursionTitle, BigDecimal excursionPrice,String imageUrl) {
        this.excursionTitle = excursionTitle;
        this.excursionPrice = excursionPrice;
        this.imageUrl = imageUrl;
    }
}
