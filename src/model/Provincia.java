package model;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;
import java.util.HashSet;
import java.util.Set;

@Data
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
@ToString(exclude = {"pais", "localidades"})
public class Provincia {
    private static long NEXT_ID = 1;

    @EqualsAndHashCode.Include
    private final long id = NEXT_ID++;

    private String nombre;
    private Pais pais;
    private Set<Localidad> localidades = new HashSet<>();

    public void agregarLocalidad(Localidad loc) {
        if (loc != null) {
            localidades.add(loc);
            loc.setProvincia(this);
        }
    }
}
