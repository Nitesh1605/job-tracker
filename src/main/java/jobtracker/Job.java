package jobtracker;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDate;

@Entity
@Table(name = "jobs")
@Data

public class Job {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    private String companyName;
    private String position;
    private String status;
    private String location;
    private LocalDate appliedDate;
    private String notes;

}
