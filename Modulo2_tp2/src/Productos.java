import lombok.*;

import java.util.Objects;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder


public class Productos {

    private int codigo;
    private String Descripcion;

    @Override
    public String toString() {
        return "Producto {" +
                "  codigo = " + codigo + "," +
                "  descripcion = '" + Descripcion + "\n" ;


    }
    public boolean equals(Object o){
        if(this==o) return true;
        if (!(o instanceof Productos)) return false;
        Productos productos = (Productos) o;
        return codigo == productos.codigo && Objects.equals(codigo,productos.Descripcion);
    }
}

