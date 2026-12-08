package foro.service.model;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;

@Entity @Table(name="comentarios")
@Getter @Setter @NoArgsConstructor
public class Comentario {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long id;
    @Column(nullable=false, length=2000)
    private String contenido;
    @Column(name="autor_id", nullable=false)
    private Long autorId;
    // Con motivo = baneado; lo escribe el microservicio de moderacion.
    @Column(name="motivo_baneo", length=500)
    private String motivoBaneo;
    @ManyToOne(fetch=FetchType.LAZY, optional=false)
    @JoinColumn(name="tema_id", nullable=false)
    private Tema tema;
}
