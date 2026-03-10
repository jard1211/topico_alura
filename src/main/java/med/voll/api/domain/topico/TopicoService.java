package med.voll.api.domain.topico;

import med.voll.api.domain.validation.PageResponse;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.UUID;

public interface TopicoService {

    TopicoDto getById(UUID uuid);

    TopicoDto save(TopicoDto dto);

    TopicoDto update(UUID uuid, TopicoDto dto);

    void disable(UUID uuid);

    PageResponse<TopicoDto> findAll(
            String titulo,
            String curso,
            Boolean estado,
            Pageable pageable
    );

    List<TopicoDto> findAllList(
            String titulo,
            String curso,
            Boolean estado
    );

}