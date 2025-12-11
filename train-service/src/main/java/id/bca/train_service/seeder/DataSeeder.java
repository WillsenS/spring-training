package id.bca.train_service.seeder;
import id.bca.train_service.entity.ScheduleEntity;
import id.bca.train_service.entity.TrainEntity;
import id.bca.train_service.repository.TrainRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Component
@RequiredArgsConstructor
public class DataSeeder implements CommandLineRunner {
    private final TrainRepository repository;
    @Override
    public void run(String... args) {
        TrainEntity c = TrainEntity.builder()
                .trainName("TRAIN_1")
                .capacity(100)
                .lastMaintained(LocalDate.now()).build();

        List<ScheduleEntity> scList = new ArrayList<>();
        for (int i=0; i< 3; i++) {
            ScheduleEntity sc = ScheduleEntity.builder()
                    .train(c)
                    .departure("JAKARTA " + i)
                    .destination("BANDUNG " + i)
                    .build();
            scList.add(sc);
        }
        c.setSchedules(scList);
        repository.save(c);

    }
}