package ma.emsi.myapp.retard_oncf.service;

import lombok.RequiredArgsConstructor;
import ma.emsi.myapp.retard_oncf.domain.Notification;
import ma.emsi.myapp.retard_oncf.domain.Voyageur;
import ma.emsi.myapp.retard_oncf.repo.NotificationRepository;
import ma.emsi.myapp.retard_oncf.web.dto.NotificationDtos;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class NotificationService {
    private final NotificationRepository notificationRepository;
    private final NotificationStreamService streamService;

    @Transactional
    public NotificationDtos.NotificationResponse notifyVoyageur(Voyageur voyageur, String message) {
        var n = Notification.builder()
                .voyageur(voyageur)
                .message(message)
                .dateEnvoi(LocalDateTime.now())
                .lu(false)
                .build();
        n = notificationRepository.save(n);
        var dto = new NotificationDtos.NotificationResponse(n.getId(), n.getMessage(), n.getDateEnvoi(), n.isLu());
        streamService.publish(voyageur.getId(), dto);
        return dto;
    }

    @Transactional(readOnly = true)
    public List<NotificationDtos.NotificationResponse> listForVoyageur(Integer voyageurId) {
        return notificationRepository.findByVoyageurIdOrderByDateEnvoiDesc(voyageurId).stream()
                .map(n -> new NotificationDtos.NotificationResponse(n.getId(), n.getMessage(), n.getDateEnvoi(), n.isLu()))
                .toList();
    }

    @Transactional
    public void markRead(Integer notificationId) {
        var n = notificationRepository.findById(notificationId)
                .orElseThrow(() -> new IllegalArgumentException("Notification introuvable"));
        n.setLu(true);
        notificationRepository.save(n);
    }
}

