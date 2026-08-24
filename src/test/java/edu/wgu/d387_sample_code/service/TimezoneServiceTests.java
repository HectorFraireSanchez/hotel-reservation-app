package edu.wgu.d387_sample_code.service;

import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;

class TimezoneServiceTests {

    private final TimezoneService timezoneService = new TimezoneService();

    @Test
    void convertsHotelPresentationTimeToEasternMountainAndUtc() {
        String[] times = timezoneService.convertPresentationTime(
                LocalDateTime.of(2026, 10, 16, 12, 30));

        assertArrayEquals(new String[]{"12:30 ET", "10:30 MT", "16:30 UTC"}, times);
    }
}
