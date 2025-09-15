package org.serg.spring.sergkusapp.spacex;

import com.fasterxml.jackson.databind.PropertyNamingStrategies;
import com.fasterxml.jackson.databind.annotation.JsonNaming;
import lombok.Data;

import java.time.LocalDate;
import java.util.List;

@Data
@JsonNaming(PropertyNamingStrategies.SnakeCaseStrategy.class)
public class Rocket {

    private int id;
    private boolean active;
    private int stages;
    private int boosters;
    private int costPerLaunch;
    private int successRatePct;
    private LocalDate firstFlight;
    private String country;
    private String company;
    private Size height;
    private Size diameter;
    private Mass mass;
    private List<PayloadWeight> payloadWeights;
    private FirstStage firstStage;
    private SecondStage secondStage;
    //    private JsonNode engines; показать без настроек, как есть.
    private Engine engines;
    private LandingLeg landingLegs;
    private List<String> flickrImages;
    private String wikipedia;
    private String description;
    private String rocketId;
    private String rocketName;
    private String rocketType;


}
