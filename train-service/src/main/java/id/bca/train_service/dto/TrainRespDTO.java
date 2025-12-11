package id.bca.train_service.dto;

import id.bca.train_service.entity.ScheduleEntity;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.scheduling.annotation.Scheduled;

import java.util.List;
import java.util.Map;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class TrainRespDTO {
    private String train_name;
    private String capacity;
    private List<ScheduleEntity> schedule;
}
