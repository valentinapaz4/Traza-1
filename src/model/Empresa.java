package model;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;
import java.util.HashSet;
import java.util.Set;

@Data
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
@ToString(exclude = "sucursales")  // 👈 evita bucle
public class Empresa {
    private static long NEXT_ID = 1;

    @EqualsAndHashCode.Include
    private final long id = NEXT_ID++;

    private String nombre;
    private String cuil;
    private Set<Sucursal> sucursales = new HashSet<>();

    public void agregarSucursal(Sucursal s) {
        if (s != null) sucursales.add(s);
    }

    public void eliminarSucursal(Sucursal s) {
        sucursales.remove(s);
    }
}
