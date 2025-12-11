package id.bca.train_service.service;

import id.bca.train_service.dto.TrainReqDTO;
import id.bca.train_service.dto.TrainRespDTO;
import id.bca.train_service.entity.TrainEntity;
import id.bca.train_service.repository.TrainRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class TrainService {
    @Autowired
    private TrainRepository trainRepository;

    public List<TrainRespDTO> getAllTrain() {
        List<TrainEntity> trainEntityList = trainRepository.findAll();
        List<TrainRespDTO> dtoList = new ArrayList<>();
        trainEntityList.forEach(each -> {
            TrainRespDTO dto = TrainRespDTO.builder()
                    .train_name(each.getTrainName())
                    .capacity(each.getCapacity() + " person")
                    .schedule(each.getSchedules())
                    .build();
            dtoList.add(dto);
        });
        return dtoList;
    }

    public TrainRespDTO createTrain(TrainReqDTO body) {
        TrainEntity entity = TrainEntity.builder()
                .trainName(body.getName())
                .capacity(body.getCapacity())
                .lastMaintained(LocalDate.now())
                .build();
        entity = trainRepository.saveAndFlush(entity);

        return TrainRespDTO.builder()
                .train_name(entity.getTrainName())
                .capacity(String.valueOf(entity.getCapacity()))
                .build();
    }

    public String updateTrain(String oldName, String newName) {
        List<TrainEntity> entities = trainRepository.findByTrainName(oldName);
        entities.forEach( each -> {
            each.setTrainName(newName);
            trainRepository.save(each);
        });
        return "OK";
    }

    public String deleteTrain(String oldName) {
        List<TrainEntity> entities = trainRepository.findByTrainName(oldName);
        entities.forEach( each -> {
            trainRepository.delete(each);
        });
        return "OK";
    }
}
