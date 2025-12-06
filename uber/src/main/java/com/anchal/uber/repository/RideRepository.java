package com.anchal.uber.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import com.anchal.uber.model.Ride;
import java.util.List;

public interface RideRepository extends MongoRepository<Ride, String> {
    List<Ride> findByUserId(String userId);
    List<Ride> findByDriverId(String driverId);
}
