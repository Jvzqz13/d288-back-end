package d288_com.example.demo.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.*;
import jakarta.persistence.GenerationType;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "vacations")
@Getter
@Setter

public class Vacation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "vacation_id")
    private Long id;

    @JsonProperty("vacation_title")
    @Column(name = "vacation_title")
    private String vacationTitle;

    private String description;

    @JsonProperty("travel_price")
    @Column(name = "travel_fare_price")
    private BigDecimal travelPrice;

    @JsonProperty("image_URL")
    @Column(name = "image_url")
    private String imageUrl;

    @CreationTimestamp
    @JsonProperty("create_date")
    @Column(name = "create_date")
    private LocalDateTime createDate;

    @UpdateTimestamp
    @JsonProperty("last_update")
    @Column(name = "last_update")
    private LocalDateTime lastUpdate;

    @JsonIgnore
    @OneToMany( mappedBy = "vacation", fetch = FetchType.LAZY)
    private Set<Excursion> excursions = new HashSet<>();

    public Vacation() {}

    public Vacation(String vacationTitle, String description, BigDecimal travelPrice, String imageUrl) {
        this.vacationTitle = vacationTitle;
        this.description = description;
        this.travelPrice = travelPrice;
        this.imageUrl = imageUrl;
    }

}
