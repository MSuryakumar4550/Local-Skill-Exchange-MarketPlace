package skill.exchange.marketplace.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import lombok.Data;

@Entity
@Data
public class Provider {
    @Id
    @GeneratedValue(strategy = jakarta.persistence.GenerationType.IDENTITY)
    private long p_id;
    private String name;
    private String email;
    private String mobile;
    private String location;
    private String skill;
    private boolean isVerified;
    private boolean isAvailable;
    private int pts;
}
