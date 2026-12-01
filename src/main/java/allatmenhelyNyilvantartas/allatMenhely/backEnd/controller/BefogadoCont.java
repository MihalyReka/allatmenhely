package allatmenhelyNyilvantartas.allatMenhely.backEnd.controller;

import allatmenhelyNyilvantartas.allatMenhely.backEnd.service.BefogadoService;
import allatmenhelyNyilvantartas.allatMenhely.backEnd.service.dto.crud.BefogadoCrudDto;
import allatmenhelyNyilvantartas.allatMenhely.backEnd.service.dto.crud.BefogadoTeljesLekeresDto;
import allatmenhelyNyilvantartas.allatMenhely.backEnd.service.dto.display.BefogadoDisplayDto;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/befogado")
@RequiredArgsConstructor
public class BefogadoCont {
    private final BefogadoService befogadoService;

    @GetMapping
    public List<BefogadoTeljesLekeresDto> getAllBefogadok() {
        return befogadoService.getAllBefogadok();
    }


    @GetMapping("/{id}")
    public BefogadoTeljesLekeresDto getBefogadoById(@PathVariable Long id) {
        return befogadoService.getBefogadoById(id);
    }

    @GetMapping("/sajat")
    public BefogadoDisplayDto getSajatBefogado(Authentication authentication) {
        return befogadoService.getSajatBefogado(authentication.getName());
    }

    @PostMapping
    public BefogadoTeljesLekeresDto createBefogado(
            @Valid @RequestBody BefogadoCrudDto befogadoCrudDto) {
        return befogadoService.createBefogado(befogadoCrudDto);
    }

    @PutMapping("/{id}")
    public BefogadoTeljesLekeresDto updateBefogado(
            @PathVariable Long id,
            @Valid @RequestBody BefogadoCrudDto befogadoCrudDto) {
        return befogadoService.updateBefogado(id, befogadoCrudDto);
    }
    @PutMapping("/{id}/athelyezes-dolgozova")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> athelyezesDolgozova(@PathVariable Long id) {
        befogadoService.athelyezesDolgozova(id);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/{id}")
    public void deleteBefogado(@PathVariable Long id) {
        befogadoService.deleteBefogado(id);
    }

}
