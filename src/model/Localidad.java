package model;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

@Data
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
@ToString(exclude = {"provincia", "domicilio"})  // 👈 evita bucle
public class Localidad {
    private static long NEXT_ID = 1;

    @EqualsAndHashCode.Include
    private final long id = NEXT_ID++;

    private String nombre;
    private Provincia provincia;
    private Domicilio domicilio;
}
