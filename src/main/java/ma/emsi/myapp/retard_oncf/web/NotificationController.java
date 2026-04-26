package ma.emsi.myapp.retard_oncf.web;

import lombok.RequiredArgsConstructor;
import ma.emsi.myapp.retard_oncf.service.NotificationService;
import ma.emsi.myapp.retard_oncf.service.NotificationStreamService;
import ma.emsi.myapp.retard_oncf.web.dto.NotificationDtos;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.method.annotation.SseEmitter;

import java.util.List;

@RestController
@RequestMapping("/api/notifications")
@RequiredArgsConstructor
public class NotificationController {
    private final NotificationService notificationService;
    private final NotificationStreamService streamService;

    @GetMapping("/by-voyageur/{voyageurId}")
    public List<NotificationDtos.NotificationResponse> list(@PathVariable Integer voyageurId) {
        return notificationService.listForVoyageur(voyageurId);
    }

    @PostMapping("/{notificationId}/read")
    public void markRead(@PathVariable Integer notificationId) {
        notificationService.markRead(notificationId);
    }

    @GetMapping(path = "/stream/{voyageurId}", produces = "text/event-stream")
    public SseEmitter stream(@PathVariable Integer voyageurId) {
        return streamService.subscribe(voyageurId);
    }
}

