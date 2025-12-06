package com.anchal.uber.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.Date;

@Document(collection = "rides")
public class Ride {
    @Id
    private String id;
    private String userId;   // passenger id
    private String driverId; // optional
    private String pickupLocation;
    private String dropLocation;
    private String status; // REQUESTED / ACCEPTED / COMPLETED
    private Date createdAt;

    // constructors, getters, setters
}
