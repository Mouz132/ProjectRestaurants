package ma.emsi.customerservice.entities;

import jakarta.persistence.Entity;
import lombok.*;

@Data
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class RestaurantProxy {
    private String nom;
    private String adresse;
    private String telephone;
    private String email;
}
