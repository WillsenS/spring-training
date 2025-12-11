package id.bca.train_service.controller;

import id.bca.train_service.dto.TrainReqDTO;
import id.bca.train_service.dto.TrainRespDTO;
import id.bca.train_service.dto.apiResponseDto.SuccessResponseDto;
import id.bca.train_service.service.TrainService;
import jakarta.websocket.server.PathParam;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/train-service")
public class TrainController {

    @Autowired
    private TrainService trainService;

    @GetMapping("/get-all")
    private ResponseEntity<SuccessResponseDto<List<TrainRespDTO>>> getAllPokemon(){
        return ResponseEntity.status(HttpStatus.OK).body(
                new SuccessResponseDto<>(trainService.getAllTrain()));
    }

    @PostMapping("/create")
    private ResponseEntity<SuccessResponseDto<TrainRespDTO>> createTrain(@RequestBody TrainReqDTO body){
        return ResponseEntity.status(HttpStatus.CREATED).body(
                new SuccessResponseDto<>(trainService.createTrain(body)));
    }

    @PutMapping("/update/{name}")
    private ResponseEntity<SuccessResponseDto<String>> updateTrain(@PathVariable("name") String oldName, @PathParam("newName") String newName){
        return ResponseEntity.status(HttpStatus.OK).body(
                new SuccessResponseDto<>(trainService.updateTrain(oldName,newName)));
    }

    @DeleteMapping("/delete/{name}")
    private ResponseEntity<SuccessResponseDto<String>> deleteTrain(@PathVariable("name") String oldName){
        return ResponseEntity.status(HttpStatus.OK).body(
                new SuccessResponseDto<>(trainService.deleteTrain(oldName)));
    }
}
