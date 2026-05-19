package com.example.exam2.controller;

import com.example.exam2.entity.Driver;
import com.example.exam2.entity.DriverEarnings;
import com.example.exam2.service.DriverService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/drivers")
public class DriverController {

    @Autowired
    private DriverService driverService;

    @PostMapping
    public ResponseEntity<?> addDriver(
            @RequestBody Driver driver) {

        try {

            return new ResponseEntity<>(
                    driverService.addDriver(driver),
                    HttpStatus.CREATED);

        } catch (IllegalArgumentException e) {

            return new ResponseEntity<>(
                    e.getMessage(),
                    HttpStatus.BAD_REQUEST);
        }
    }

    @GetMapping
    public ResponseEntity<List<Driver>>
    getAllDrivers() {

        return new ResponseEntity<>(
                driverService.getAllDrivers(),
                HttpStatus.OK);
    }

    @PatchMapping("/{id}")
    public ResponseEntity<?> updateAvailability(
            @PathVariable Long id,
            @RequestParam String status) {

        try {

            return new ResponseEntity<>(
                    driverService.updateAvailability(
                            id,
                            status),
                    HttpStatus.OK);

        } catch (IllegalStateException e) {

            return new ResponseEntity<>(
                    e.getMessage(),
                    HttpStatus.CONFLICT);

        } catch (RuntimeException e) {

            return new ResponseEntity<>(
                    e.getMessage(),
                    HttpStatus.NOT_FOUND);
        }
    }

    @GetMapping("/earnings")
    public ResponseEntity<List<DriverEarnings>>
    getDriverEarnings() {

        return new ResponseEntity<>(
                driverService.getDriverEarnings(),
                HttpStatus.OK);
    }
}
