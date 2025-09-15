package org.serg.spring.sergkusapp.spacex;

import com.fasterxml.jackson.databind.PropertyNamingStrategies;
import com.fasterxml.jackson.databind.annotation.JsonNaming;
import lombok.Data;

@Data
@JsonNaming(PropertyNamingStrategies.SnakeCaseStrategy.class)
public class Stage {

    private boolean reusable;
    private int engines;
    private int fuelAmountTons;
    private int burnTimeSec;

}
