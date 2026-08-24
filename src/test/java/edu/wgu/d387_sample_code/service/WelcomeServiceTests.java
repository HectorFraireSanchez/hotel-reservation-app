package edu.wgu.d387_sample_code.service;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;

class WelcomeServiceTests {

    private final WelcomeService welcomeService = new WelcomeService();

    @Test
    void loadsEnglishAndFrenchMessagesInStableOrder() throws InterruptedException {
        assertArrayEquals(
                new String[]{"Welcome to the Landon Hotel!", "Bienvenue à l’hôtel Landon !"},
                welcomeService.getWelcomeMessages());
    }
}
