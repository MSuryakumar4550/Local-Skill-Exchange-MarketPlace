package skill.exchange.marketplace.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import lombok.Data;

@Entity
@Data
public class Customer {
    @Id
    @GeneratedValue(strategy = jakarta.persistence.GenerationType.IDENTITY)
    private long c_id;
    private String name;
    private String email;
    private String password;
    private String mobile;
    private String location;
    private int pts;
    private boolean isVerified;
}
