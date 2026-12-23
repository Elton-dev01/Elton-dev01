package dev.elton.netops;

import java.time.OffsetDateTime;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import jakarta.validation.constraints.PositiveOrZero;

public record Incident(long id, String title, String site, Severity severity, Status status,
                       String createdBy, OffsetDateTime createdAt, long version) {
    public enum Severity { LOW, MEDIUM, HIGH, CRITICAL }
    public enum Status {
        OPEN, INVESTIGATING, RESOLVED;
        boolean canMoveTo(Status next) {
            return (this == OPEN && next == INVESTIGATING)
                || (this == INVESTIGATING && next == RESOLVED)
                || (this == RESOLVED && next == OPEN);
        }
    }
    public record Create(@NotBlank @Size(max=120) String title,
                         @NotBlank @Size(max=80) String site, @NotNull Severity severity) {}
    public record Transition(@NotNull Status status, @NotNull @PositiveOrZero Long version,
                             @NotBlank @Size(max=500) String note) {}
    public record Event(long id, Status fromStatus, Status toStatus, String actor,
                        String note, OffsetDateTime occurredAt) {}
}
