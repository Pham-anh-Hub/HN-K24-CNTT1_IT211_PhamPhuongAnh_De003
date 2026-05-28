package hackathon003.hnk24cntt1_it211_phamphuonganh_de003.model.entity;

import hackathon003.hnk24cntt1_it211_phamphuonganh_de003.model.enums.MovementType;
import hackathon003.hnk24cntt1_it211_phamphuonganh_de003.model.enums.WatchStatus;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


@Entity
@Table(name = "watches")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class Watch {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String model_name;
    private String brand;
    private Double price;
    private MovementType movement_type;
    private WatchStatus status;

    private boolean is_deleted;
}
