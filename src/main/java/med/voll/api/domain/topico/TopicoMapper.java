package med.voll.api.domain.topico;


import org.mapstruct.*;

@Mapper(componentModel = "spring")
public interface TopicoMapper {

    TopicoDto toDto(TopicoEntity entity);

    TopicoEntity toEntity(TopicoDto dto);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    @Mapping(target = "uuidTopico", ignore = true)
    void updateEntityFromDto(
            TopicoDto dto,
            @MappingTarget TopicoEntity entity);

}