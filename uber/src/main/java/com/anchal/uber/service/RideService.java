package com.anchal.uber.service;

import com.anchal.uber.model.Ride;
import com.anchal.uber.repository.RideRepository;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;
import java.util.Optional;

@Service
public class RideService {

    private final RideRepository rideRepository;

    public RideService(RideRepository rideRepository) {
        this.rideRepository = rideRepository;
    }

    public Ride createRide(String userId, String pickupLocation, String dropLocation) {
        Ride r = new Ride();
        r.setUserId(userId);
        r.setPickupLocation(pickupLocation);
        r.setDropLocation(dropLocation);
        r.setStatus("REQUESTED");
        r.setCreatedAt(new Date());
        return rideRepository.save(r);
    }

    public Optional<Ride> assignDriver(Ride ride, String driverId) {
        if (ride.getStatus().equals("REQUESTED")) {
            ride.setDriverId(driverId);
            ride.setStatus("ACCEPTED");
            return Optional.of(rideRepository.save(ride));
        }
        return Optional.empty();
    }

    public Ride completeRide(Ride ride) {
        if (!ride.getStatus().equals("COMPLETED")) {
            ride.setStatus("COMPLETED");
            return rideRepository.save(ride);
        }
        return ride;
    }

    public List<Ride> getRidesByUser(String userId) {
        return rideRepository.findByUserId(userId);
    }

    public List<Ride> getRidesByDriver(String driverId) {
        return rideRepository.findByDriverId(driverId);
    }
}
