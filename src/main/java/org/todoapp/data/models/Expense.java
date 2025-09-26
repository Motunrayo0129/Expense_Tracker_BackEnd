package org.todoapp.data.models;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDate;

@Data
@Document(collection = "trackers")

public class Tracker {

    @Id
    private String trackerId;
    private String title;
    private String description;
    private Category category;
    private LocalDate date;
    private double amount;

}

