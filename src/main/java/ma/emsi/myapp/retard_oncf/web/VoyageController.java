package ma.emsi.myapp.retard_oncf.web;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import ma.emsi.myapp.retard_oncf.service.VoyageService;
import ma.emsi.myapp.retard_oncf.web.dto.VoyageDtos;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/voyages")
@RequiredArgsConstructor
public class VoyageController {
    private final VoyageService voyageService;

    @GetMapping
    public List<VoyageDtos.VoyageResponse> list() {
        return voyageService.list();
    }

    @GetMapping("/{id}")
    public VoyageDtos.VoyageResponse get(@PathVariable Integer id) {
        return voyageService.get(id);
    }

    @PostMapping
    public VoyageDtos.VoyageResponse create(@Valid @RequestBody VoyageDtos.CreateVoyageRequest req) {
        return voyageService.create(req);
    }

    @PutMapping("/{id}")
    public VoyageDtos.VoyageResponse update(@PathVariable Integer id, @Valid @RequestBody VoyageDtos.UpdateVoyageRequest req) {
        return voyageService.update(id, req);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Integer id) {
        voyageService.delete(id);
    }
}

