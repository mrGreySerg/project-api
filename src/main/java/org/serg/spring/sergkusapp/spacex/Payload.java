package org.serg.spring.sergkusapp.spacex;

import com.fasterxml.jackson.databind.PropertyNamingStrategies;
import com.fasterxml.jackson.databind.annotation.JsonNaming;
import lombok.Data;

@Data
@JsonNaming(PropertyNamingStrategies.SnakeCaseStrategy.class)
public class Payload {
    private String option_1;
    private String option_2;
    private CompositeFairing compositeFairing;
}
