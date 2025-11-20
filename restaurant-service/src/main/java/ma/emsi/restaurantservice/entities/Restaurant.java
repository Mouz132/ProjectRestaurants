package ma.emsi.restaurantservice.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

@Entity
@NoArgsConstructor @AllArgsConstructor @Getter @Setter
public class Restaurant {

    @Id
    @GeneratedValue
    private int id;

    private String name;
    private String address;

    @Column(columnDefinition = "TEXT")
    private String description;

    private String phone;
    private String email;

    @Column(unique = true)
    private String googlePlaceId;

    @Column(precision = 10, scale = 8)
    private BigDecimal latitude;

    @Column(precision = 11, scale = 8)
    private BigDecimal longitude;

    @Enumerated(EnumType.STRING)
    private PriceRange priceRange;

    @Enumerated(EnumType.STRING)
    private SpecialityEnum speciality;

    @Column(precision = 3, scale = 2)
    private BigDecimal averageRating;

    @Enumerated(EnumType.STRING)
    private RestaurantStatus status;

    private Integer totalReviews = 0;

}
