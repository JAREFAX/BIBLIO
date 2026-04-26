package ma.emsi.myapp.retard_oncf.web;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import ma.emsi.myapp.retard_oncf.service.RetardService;
import ma.emsi.myapp.retard_oncf.web.dto.RetardDtos;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/retards")
@RequiredArgsConstructor
public class RetardController {
    private final RetardService retardService;

    @PostMapping
    public RetardDtos.RetardResponse declare(@Valid @RequestBody RetardDtos.DeclareRetardRequest req) {
        return retardService.declarerRetard(req.voyageId(), req.duree(), req.raison());
    }

    @GetMapping("/by-voyage/{voyageId}")
    public List<RetardDtos.RetardResponse> listByVoyage(@PathVariable Integer voyageId) {
        return retardService.listByVoyage(voyageId);
    }
}

