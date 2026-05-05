package skill.exchange.marketplace.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.Data;

@Entity
@Data
public class Service_Allotment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long sa_id;
    @JoinColumn(name = "c_id")
    @ManyToOne
    private Customer customer;
    @JoinColumn(name = "p_id")
    @ManyToOne
    private Provider provider;
    @JoinColumn(name = "s_id")
    @ManyToOne
    private Services service;
    private boolean status;
    private int c_pts;
    private int p_pts;
}
