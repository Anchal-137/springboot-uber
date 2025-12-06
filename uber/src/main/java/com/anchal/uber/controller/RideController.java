package com.anchal.uber.controller;

import com.anchal.uber.model.Ride;
import com.anchal.uber.model.User;
import com.anchal.uber.repository.UserRepository;
import com.anchal.uber.service.RideService;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/rides")
public class RideController {

    private final RideService rideService;
    private final UserRepository userRepository;

    public RideController(RideService rideService, UserRepository userRepository) {
        this.rideService = rideService;
        this.userRepository = userRepository;
    }

    @PostMapping("/request")
    public Ride requestRide(@RequestParam String username,
                            @RequestParam String pickupLocation,
                            @RequestParam String dropLocation) {

        Optional<User> userOpt = userRepository.findByUsername(username);
        if (userOpt.isEmpty()) {
            throw new RuntimeException("User not found");
        }

        User user = userOpt.get();
        return rideService.createRide(user.getId(), pickupLocation, dropLocation);
    }

    @PostMapping("/assign")
    public Ride assignDriver(@RequestParam String rideId, @RequestParam String driverUsername) {
        Optional<User> driverOpt = userRepository.findByUsername(driverUsername);
        if (driverOpt.isEmpty()) {
            throw new RuntimeException("Driver not found");
        }

        Optional<Ride> rideOpt = rideService.getRidesByUser(driverOpt.get().getId())
                .stream().filter(r -> r.getId().equals(rideId)).findFirst();

        if (rideOpt.isEmpty()) {
            throw new RuntimeException("Ride not found");
        }

        return rideService.assignDriver(rideOpt.get(), driverOpt.get().getId())
                .orElseThrow(() -> new RuntimeException("Ride cannot be assigned"));
    }

    @PostMapping("/complete")
    public Ride completeRide(@RequestParam String rideId) {
        Optional<Ride> rideOpt = rideService.getRidesByUser(rideId)
                .stream().filter(r -> r.getId().equals(rideId)).findFirst();

        if (rideOpt.isEmpty()) {
            throw new RuntimeException("Ride not found");
        }

        return rideService.completeRide(rideOpt.get());
    }
}
