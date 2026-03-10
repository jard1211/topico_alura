package med.voll.api.domain.topico;

import lombok.RequiredArgsConstructor;
import med.voll.api.domain.validation.PageResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class TopicoServiceImpl implements TopicoService {

    private final TopicoRepository repository;
    private final TopicoMapper mapper;

    @Override
    @Transactional(readOnly = true)
    public List<TopicoDto> findAllList(
            String titulo,
            String curso,
            Boolean estado
    ) {

        return repository.findAllWithFiltersList(
                        titulo,
                        curso,
                        estado)
                .stream()
                .map(mapper::toDto)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public TopicoDto getById(UUID uuid) {
        return mapper.toDto(
                repository.findById(uuid)
                        .orElseThrow(() -> new ResponseStatusException(
                                HttpStatus.NOT_FOUND,
                                "Tópico no encontrado"
                        ))
        );
    }

    @Override
    @Transactional
    public TopicoDto save(TopicoDto dto) {

        TopicoEntity entity = mapper.toEntity(dto);
        entity.setEstado(true);

        return mapper.toDto(repository.save(entity));
    }

    @Override
    @Transactional
    public TopicoDto update(UUID uuid, TopicoDto dto) {

        TopicoEntity entity = repository
                .findById(uuid)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Tópico no encontrado"
                ));

        mapper.updateEntityFromDto(dto, entity);

        return mapper.toDto(repository.save(entity));
    }

    @Override
    @Transactional
    public void disable(UUID uuid) {

        TopicoEntity entity = repository
                .findById(uuid)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Tópico no encontrado o ya deshabilitado"
                ));

        entity.setEstado(false);

        repository.save(entity);
    }

    @Override
    @Transactional(readOnly = true)
    public PageResponse<TopicoDto> findAll(
            String titulo,
            String curso,
            Boolean estado,
            Pageable pageable
    ) {

        Page<TopicoEntity> page = repository.findAllWithFilters(
                titulo,
                curso,
                estado,
                pageable
        );

        return new PageResponse<>(

                page.stream()
                        .map(mapper::toDto)
                        .toList(),

                page.getNumber(),
                page.getSize(),
                page.getTotalElements(),
                page.getTotalPages()
        );
    }

}