package software.ulpgc.attendance.domain.schedule;

import java.time.Duration;
import java.time.LocalDate;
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
        Duration difference = Duration.between(start, end);
        return endsNextDay() ? difference.plusDays(1) : difference;
    }

    public WorkInterval on(LocalDate date) {
        LocalDate endDate = endsNextDay() ? date.plusDays(1) : date;
        return new WorkInterval(date.atTime(start), endDate.atTime(end));
    }
}