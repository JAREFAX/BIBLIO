package ma.emsi.myapp.retard_oncf.service;

import lombok.extern.slf4j.Slf4j;
import ma.emsi.myapp.retard_oncf.web.dto.NotificationDtos;
import org.springframework.stereotype.Service;
import org.springframework.web.servlet.mvc.method.annotation.SseEmitter;

import java.io.IOException;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

@Service
@Slf4j
public class NotificationStreamService {
    private final Map<Integer, Set<SseEmitter>> emittersByVoyageur = new ConcurrentHashMap<>();

    public SseEmitter subscribe(Integer voyageurId) {
        var emitter = new SseEmitter(0L);
        emittersByVoyageur.computeIfAbsent(voyageurId, k -> ConcurrentHashMap.newKeySet()).add(emitter);
        emitter.onCompletion(() -> remove(voyageurId, emitter));
        emitter.onTimeout(() -> remove(voyageurId, emitter));
        emitter.onError(e -> remove(voyageurId, emitter));
        return emitter;
    }

    public void publish(Integer voyageurId, NotificationDtos.NotificationResponse notif) {
        var emitters = emittersByVoyageur.get(voyageurId);
        if (emitters == null || emitters.isEmpty()) return;
        for (var emitter : emitters) {
            try {
                emitter.send(SseEmitter.event().name("notification").data(notif));
            } catch (IOException e) {
                log.debug("SSE send failed, removing emitter", e);
                remove(voyageurId, emitter);
            }
        }
    }

    private void remove(Integer voyageurId, SseEmitter emitter) {
        var emitters = emittersByVoyageur.get(voyageurId);
        if (emitters == null) return;
        emitters.remove(emitter);
        if (emitters.isEmpty()) emittersByVoyageur.remove(voyageurId);
    }
}

