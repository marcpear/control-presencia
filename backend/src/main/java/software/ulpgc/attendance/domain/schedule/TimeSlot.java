package software.ulpgc.attendance.domain.schedule;

import java.time.Duration;
import java.time.LocalTime;
import java.util.Objects;

public record TimeSlot(LocalTime start, LocalTime end) {
    public TimeSlot {
        Objects.requireNonNull(start, "start");
        Objects.requireNonNull(end, "end");
    }

    public boolean endsNextDay() {
        return !end.isAfter(start);
    }

    public Duration duration() {
        Duration sameDay = Duration.between(start, end);
        return endsNextDay() ? sameDay.plusDays(1) : sameDay;
    }
}