package ma.emsi.myapp.retard_oncf.web.dto;

import java.time.LocalDateTime;

public final class NotificationDtos {
    private NotificationDtos() {}

    public record NotificationResponse(
            Integer id,
            String message,
            LocalDateTime dateEnvoi,
            boolean lu
    ) {}
}

