package med.voll.api.domain.topico;

import jakarta.persistence.*;
import lombok.*;

import java.util.UUID;

@Entity
@Table(name = "topicos")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class TopicoEntity {

    @Id
    @GeneratedValue
    @Column(name = "uuid_topico", nullable = false, updatable = false)
    private UUID uuidTopico;

    @Column(name = "titulo", length = 255, nullable = false)
    private String titulo;

    @Column(name = "mensaje", columnDefinition = "TEXT", nullable = false)
    private String mensaje;

    @Column(name = "curso", length = 150, nullable = false)
    private String curso;

    @Column(name = "estado")
    private Boolean estado;

}