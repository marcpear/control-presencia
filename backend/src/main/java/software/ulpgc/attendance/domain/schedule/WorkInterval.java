package software.ulpgc.attendance.domain.schedule;

import java.time.LocalDateTime;
import java.util.Objects;

public record WorkInterval(LocalDateTime start, LocalDateTime end) {
    public WorkInterval {
        Objects.requireNonNull(start, "start");
        Objects.requireNonNull(end, "end");
        if (!end.isAfter(start)) throw new IllegalArgumentException("The interval must end after it starts");
    }
}