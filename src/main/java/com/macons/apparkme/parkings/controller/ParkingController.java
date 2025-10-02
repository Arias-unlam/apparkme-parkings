package com.macons.apparkme.parkings.controller;

import com.macons.apparkme.parkings.dto.ParkingDTO;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
@CrossOrigin(origins = "http://localhost:4200")
@RequestMapping("/apparkme/api/parkings/v1")
public class ParkingController {

    @CrossOrigin(origins = "http://localhost:4200")
    @GetMapping("/parkings")
    public ResponseEntity getParkings(){
        log.info("CAI POR ESTE ENDPOINT DE PARKINGS");
        ParkingDTO parkingDTO = ParkingDTO.builder()
                .id(12)
                .name("Roberto").address("av. robertario 123").build();
        return new ResponseEntity(parkingDTO, HttpStatus.OK);
    }

}
