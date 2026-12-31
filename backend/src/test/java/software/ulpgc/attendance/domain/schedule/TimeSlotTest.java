package software.ulpgc.attendance.domain.schedule;

import org.junit.jupiter.api.Test;

import java.time.Duration;
import java.time.LocalTime;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class TimeSlotTest {
    private static final TimeSlot OFFICE = slot("08:00", "15:00");
    private static final TimeSlot RESTAURANT_DINNER = slot("20:00", "00:00");
    private static final TimeSlot HOSPITAL_NIGHT = slot("22:00", "08:00");
    private static final TimeSlot HOSPITAL_FULL_DAY = slot("08:00", "08:00");

    @Test
    void a_slot_within_the_same_day_does_not_end_the_next_day() {
        assertFalse(OFFICE.endsNextDay());
        assertEquals(Duration.ofHours(7), OFFICE.duration());
    }

    @Test
    void a_slot_until_midnight_ends_the_next_day() {
        assertTrue(RESTAURANT_DINNER.endsNextDay());
        assertEquals(Duration.ofHours(4), RESTAURANT_DINNER.duration());
    }

    @Test
    void a_night_slot_crosses_midnight() {
        assertTrue(HOSPITAL_NIGHT.endsNextDay());
        assertEquals(Duration.ofHours(10), HOSPITAL_NIGHT.duration());
    }

    @Test
    void a_slot_with_equal_start_and_end_lasts_a_full_day() {
        assertTrue(HOSPITAL_FULL_DAY.endsNextDay());
        assertEquals(Duration.ofHours(24), HOSPITAL_FULL_DAY.duration());
    }

    @Test
    void a_slot_needs_both_start_and_end() {
        assertThrows(NullPointerException.class, () -> new TimeSlot(null, LocalTime.NOON));
        assertThrows(NullPointerException.class, () -> new TimeSlot(LocalTime.NOON, null));
    }

    private static TimeSlot slot(String start, String end) {
        return new TimeSlot(LocalTime.parse(start), LocalTime.parse(end));
    }
}