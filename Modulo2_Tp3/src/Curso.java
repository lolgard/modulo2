import lombok.*;

@AllArgsConstructor
@Builder
@NoArgsConstructor
@Getter
@Setter

public class Curso {

    private String nombre;
    private String docente;

    @Override
    public String toString() {
        return "Curso{" +
                "nombre='" + nombre + '\'' +
                ", docente='" + docente + '\'' +
                '}';
    }
}
