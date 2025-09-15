package org.serg.spring.sergkusapp.spacex;

import lombok.Data;

@Data
public class SecondStage extends Stage {
    private Thrust thrust;
    private Payload payloads;
}
