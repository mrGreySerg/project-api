package org.serg.spring.sergkusapp.service;

import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Conditional;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;

@Service
//@Profile("dev")
@ConditionalOnProperty(name = "devOrProd.property",
havingValue = "dev")
public class DevTestServiceImpl implements TestService {
    @Override
    public String greed() {
        return "This is dev service";
    }
}
