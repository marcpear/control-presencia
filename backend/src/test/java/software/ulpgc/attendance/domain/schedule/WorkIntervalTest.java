package software.ulpgc.attendance.domain.schedule;

import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.assertThrows;

class WorkIntervalTest {
    private static final LocalDateTime EIGHT = LocalDateTime.parse("2027-01-05T08:00");
    private static final LocalDateTime THREE = LocalDateTime.parse("2027-01-05T15:00");

    @Test
    void an_interval_cannot_end_before_it_starts() {
        assertThrows(IllegalArgumentException.class, () -> new WorkInterval(THREE, EIGHT));
    }

    @Test
    void an_interval_cannot_be_empty() {
        assertThrows(IllegalArgumentException.class, () -> new WorkInterval(EIGHT, EIGHT));
    }

    @Test
    void an_interval_needs_both_start_and_end() {
        assertThrows(NullPointerException.class, () -> new WorkInterval(null, THREE));
        assertThrows(NullPointerException.class, () -> new WorkInterval(EIGHT, null));
    }
}
