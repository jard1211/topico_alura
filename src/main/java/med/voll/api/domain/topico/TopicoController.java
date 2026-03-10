package med.voll.api.domain.topico;
import lombok.RequiredArgsConstructor;
import med.voll.api.domain.validation.OnCreate;
import med.voll.api.domain.validation.OnUpdate;
import med.voll.api.domain.validation.PageResponse;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/topicos")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class TopicoController {

    private final TopicoService service;

    @GetMapping
    public ResponseEntity<List<TopicoDto>> findAllList(
            @RequestParam(required = false) String titulo,
            @RequestParam(required = false) String curso,
            @RequestParam(required = false) Boolean estado
    ) {

        return ResponseEntity.ok(
                service.findAllList(
                        titulo,
                        curso,
                        estado
                )
        );

    }

    @GetMapping("/{uuid}")
    public ResponseEntity<TopicoDto> getById(@PathVariable UUID uuid) {
        return ResponseEntity.ok(service.getById(uuid));
    }

    @PostMapping
    public ResponseEntity<TopicoDto> create(
            @Validated(OnCreate.class)
            @RequestBody TopicoDto dto
    ) {

        return new ResponseEntity<>(
                service.save(dto),
                HttpStatus.CREATED
        );

    }

    @PutMapping("/{uuid}")
    public ResponseEntity<TopicoDto> update(
            @PathVariable UUID uuid,
            @Validated(OnUpdate.class)
            @RequestBody TopicoDto dto
    ) {

        return ResponseEntity.ok(service.update(uuid, dto));

    }

    @DeleteMapping("/{uuid}")
    public ResponseEntity<Void> delete(@PathVariable UUID uuid) {

        service.disable(uuid);

        return ResponseEntity.noContent().build();

    }

    @GetMapping("/page")
    public ResponseEntity<PageResponse<TopicoDto>> findAll(
            @RequestParam(required = false) String titulo,
            @RequestParam(required = false) String curso,
            @RequestParam(required = false) Boolean estado,
            Pageable pageable
    ) {

        return ResponseEntity.ok(
                service.findAll(
                        titulo,
                        curso,
                        estado,
                        pageable
                )
        );

    }

}