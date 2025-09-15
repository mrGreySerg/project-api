package org.serg.spring.sergkusapp.spacex;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
public class Thrust {

    @JsonProperty("kN")
    private int kN;

    @JsonProperty("lbf")
    private int lbf;

}
