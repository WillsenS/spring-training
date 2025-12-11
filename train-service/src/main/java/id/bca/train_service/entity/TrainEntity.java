package id.bca.train_service.entity;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.util.List;

@Entity
@Table(name = "train")
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class TrainEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String trainName;
    private Integer capacity;
    private LocalDate lastMaintained;
    @OneToMany(mappedBy = "train", fetch = FetchType.LAZY, cascade = CascadeType.ALL)
    @JsonIgnoreProperties("train")
    private List<ScheduleEntity> schedules;
}
