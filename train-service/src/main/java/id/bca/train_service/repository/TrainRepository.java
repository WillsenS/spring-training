package id.bca.train_service.repository;

import id.bca.train_service.entity.TrainEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TrainRepository extends JpaRepository<TrainEntity,Long> {
    List<TrainEntity> findByTrainName(String oldName);
}
