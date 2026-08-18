package com.military.management.config;

import com.military.management.service.RankedSoldierAccountService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataSeeder {

    @Bean
    public CommandLineRunner seedRankedSoldiers(RankedSoldierAccountService rankedSoldierAccountService) {
        return args -> rankedSoldierAccountService.ensureRankedSoldierAccounts();
    }
}
