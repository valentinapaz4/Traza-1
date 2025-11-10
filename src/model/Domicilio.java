package model;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

@Data
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
@ToString(exclude = "localidad")  // 👈 evita recursión
public class Domicilio {
    private static long NEXT_ID = 1;

    @EqualsAndHashCode.Include
    private final long id = NEXT_ID++;

    private String calle;
    private String numero;
    private Localidad localidad;
}
