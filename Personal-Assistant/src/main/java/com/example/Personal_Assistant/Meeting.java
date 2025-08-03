package com.example.Personal_Assistant;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Meeting {
    private String id;
    private String title;
    private String description;
    private LocalDateTime StartTime;
    private LocalDateTime endTime;
    private String Location;

}
