package model;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;
import java.util.HashSet;
import java.util.Set;

@Data
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
@ToString(exclude = "provincias")
public class Pais {
    private static long NEXT_ID = 1;

    @EqualsAndHashCode.Include
    private final long id = NEXT_ID++;

    private String nombre;
    private Set<Provincia> provincias = new HashSet<>();

    public void agregarProvincia(Provincia provincia) {
        if (provincia != null) {
            provincias.add(provincia);
            provincia.setPais(this);
        }
    }
}
