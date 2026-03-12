package jar.model;



import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDate;
@Entity
@Data
public class Transaction {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String type; // INCOME / EXPENSE
    private String category;
    private Double amount;
    private LocalDate date;

    @ManyToOne
    private User user;
}