package med.voll.api.domain.topico;

import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-03-08T12:49:19-0500",
    comments = "version: 1.6.2, compiler: javac, environment: Java 21.0.10 (Microsoft)"
)
@Component
public class TopicoMapperImpl implements TopicoMapper {

    @Override
    public TopicoDto toDto(TopicoEntity entity) {
        if ( entity == null ) {
            return null;
        }

        TopicoDto topicoDto = new TopicoDto();

        topicoDto.setUuidTopico( entity.getUuidTopico() );
        topicoDto.setTitulo( entity.getTitulo() );
        topicoDto.setMensaje( entity.getMensaje() );
        topicoDto.setCurso( entity.getCurso() );
        topicoDto.setEstado( entity.getEstado() );

        return topicoDto;
    }

    @Override
    public TopicoEntity toEntity(TopicoDto dto) {
        if ( dto == null ) {
            return null;
        }

        TopicoEntity topicoEntity = new TopicoEntity();

        topicoEntity.setUuidTopico( dto.getUuidTopico() );
        topicoEntity.setTitulo( dto.getTitulo() );
        topicoEntity.setMensaje( dto.getMensaje() );
        topicoEntity.setCurso( dto.getCurso() );
        topicoEntity.setEstado( dto.getEstado() );

        return topicoEntity;
    }

    @Override
    public void updateEntityFromDto(TopicoDto dto, TopicoEntity entity) {
        if ( dto == null ) {
            return;
        }

        if ( dto.getTitulo() != null ) {
            entity.setTitulo( dto.getTitulo() );
        }
        if ( dto.getMensaje() != null ) {
            entity.setMensaje( dto.getMensaje() );
        }
        if ( dto.getCurso() != null ) {
            entity.setCurso( dto.getCurso() );
        }
        if ( dto.getEstado() != null ) {
            entity.setEstado( dto.getEstado() );
        }
    }
}
