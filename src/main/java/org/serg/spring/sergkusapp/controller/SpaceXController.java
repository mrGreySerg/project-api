package org.serg.spring.sergkusapp.controller;

import org.serg.spring.sergkusapp.spacex.Rocket;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

@RestController
@RequestMapping(path = "/spacex")
public class SpaceXController {

    private final RestTemplate restTemplate = new RestTemplate();

    @GetMapping(path = "/rocket/{id}")
    public Rocket getRockerRow(@PathVariable String id) {
        String url = "https://api.spacexdata.com/v3/rockets/" + id;
        return restTemplate.getForObject(url, Rocket.class);
    }

}
