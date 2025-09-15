package org.serg.spring.sergkusapp.spacex;

import com.fasterxml.jackson.databind.PropertyNamingStrategies;
import com.fasterxml.jackson.databind.annotation.JsonNaming;
import lombok.Data;

@Data
@JsonNaming(PropertyNamingStrategies.SnakeCaseStrategy.class)
public class Engine {
    private int number;
    private String type;
    private String version;
    private String layout;
    private Isp isp;
    private int engineLossMax;
    private String propellant_1;
    private String propellant_2;
    private Thrust thrustSeaLevel;
    private  Thrust thrustVacuum;
    private double thrustToWeight;
}
