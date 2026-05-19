package com.example.exam2.controller;

import com.example.exam2.entity.Rider;
import com.example.exam2.service.RiderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/riders")
public class RiderController {

    @Autowired
    private RiderService riderService;

    @PostMapping
    public ResponseEntity<?> addRider(
            @RequestBody Rider rider) {

        try {

            return new ResponseEntity<>(
                    riderService.addRider(rider),
                    HttpStatus.CREATED);

        } catch (IllegalArgumentException e) {

            return new ResponseEntity<>(
                    e.getMessage(),
                    HttpStatus.BAD_REQUEST);
        }
    }

    @GetMapping
    public ResponseEntity<List<Rider>>
    getAllRiders() {

        return new ResponseEntity<>(
                riderService.getAllRiders(),
                HttpStatus.OK);
    }
}
