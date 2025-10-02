package org.serg.spring.sergkusapp.service;

import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;

@Service
//@Profile("prod")
@ConditionalOnProperty(name = "devOrProd.property",
havingValue = "prod")
public class ProdTestServiceImpl implements TestService {
    @Override
    public String greed() {
        return "This is prod service";
    }
}
