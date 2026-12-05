package carsystem.common;

import java.time.Duration;
import java.time.LocalDateTime;

public abstract class RentalSession {
    private LocalDateTime startTime;
    private LocalDateTime endTime;

    public RentalSession(LocalDateTime startTime, LocalDateTime endTime) {
        this.startTime = startTime;
        this.endTime = endTime;
    }

    public LocalDateTime getStartTime() {
        return startTime;
    }

    public LocalDateTime getEndTime() {
        return endTime;
    }

    public int calculateFee() {
        long durationInMinutes = Duration.between(startTime, endTime).toMinutes();
        int fee = (int) (durationInMinutes * 1000); // 분당 1000원
        return fee;
    }

    public void setEndTime(LocalDateTime endTime) {
        this.endTime = endTime;
    }
}
