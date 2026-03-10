package med.voll.api.domain.topico;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;
import med.voll.api.domain.validation.OnCreate;

import java.util.UUID;

@Data
public class TopicoDto {

    private UUID uuidTopico;

    @NotBlank(groups = OnCreate.class)
    @Size(max = 255)
    private String titulo;

    @NotBlank(groups = OnCreate.class)
    private String mensaje;

    @NotBlank(groups = OnCreate.class)
    @Size(max = 150)
    private String curso;

    private Boolean estado;

}