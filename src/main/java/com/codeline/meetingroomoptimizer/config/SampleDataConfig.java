package com.codeline.meetingroomoptimizer.config;

import com.codeline.meetingroomoptimizer.model.Room;
import com.codeline.meetingroomoptimizer.repository.RoomRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SampleDataConfig {

    @Bean
    CommandLineRunner loadSampleRooms(RoomRepository roomRepository) {
        return args -> {
            if (roomRepository.count() == 0) {
                roomRepository.save(new Room("Alpha", 4, 1, false, false));
                roomRepository.save(new Room("Beta", 8, 1, true, false));
                roomRepository.save(new Room("Gamma", 12, 2, true, true));
                roomRepository.save(new Room("Delta", 20, 2, true, true));
            }
        };
    }
}
