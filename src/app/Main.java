package app;

import model.*;
import java.util.HashSet;
import java.util.Optional;
import java.util.Set;


public class Main {

    private static final Set<Empresa> empresas = new HashSet<>();

    public static void main(String[] args) {

        Pais argentina = new Pais();
        argentina.setNombre("Argentina");

        Provincia bsAs = new Provincia();
        bsAs.setNombre("Buenos Aires");
        argentina.agregarProvincia(bsAs);

        Provincia cordoba = new Provincia();
        cordoba.setNombre("Córdoba");
        argentina.agregarProvincia(cordoba);

        Localidad caba = new Localidad();
        caba.setNombre("CABA");
        bsAs.agregarLocalidad(caba);

        Localidad laPlata = new Localidad();
        laPlata.setNombre("La Plata");
        bsAs.agregarLocalidad(laPlata);

        Localidad cbaCapital = new Localidad();
        cbaCapital.setNombre("Córdoba Capital");
        cordoba.agregarLocalidad(cbaCapital);

        Localidad carlosPaz = new Localidad();
        carlosPaz.setNombre("Villa Carlos Paz");
        cordoba.agregarLocalidad(carlosPaz);

        Domicilio domCaba = new Domicilio();
        domCaba.setCalle("Av. Corrientes");
        domCaba.setNumero("1000");
        domCaba.setLocalidad(caba);
        caba.setDomicilio(domCaba);

        Domicilio domLaPlata = new Domicilio();
        domLaPlata.setCalle("Calle 50");
        domLaPlata.setNumero("1234");
        domLaPlata.setLocalidad(laPlata);
        laPlata.setDomicilio(domLaPlata);

        Domicilio domCbaCapital = new Domicilio();
        domCbaCapital.setCalle("Bv. San Juan");
        domCbaCapital.setNumero("200");
        domCbaCapital.setLocalidad(cbaCapital);
        cbaCapital.setDomicilio(domCbaCapital);

        Domicilio domCarlosPaz = new Domicilio();
        domCarlosPaz.setCalle("Av. San Martín");
        domCarlosPaz.setNumero("50");
        domCarlosPaz.setLocalidad(carlosPaz);
        carlosPaz.setDomicilio(domCarlosPaz);

        Sucursal suc1 = new Sucursal();
        suc1.setNombre("Sucursal CABA");
        suc1.setDomicilio(domCaba);

        Sucursal suc2 = new Sucursal();
        suc2.setNombre("Sucursal La Plata");
        suc2.setDomicilio(domLaPlata);

        Sucursal suc3 = new Sucursal();
        suc3.setNombre("Sucursal Córdoba Capital");
        suc3.setDomicilio(domCbaCapital);

        Sucursal suc4 = new Sucursal();
        suc4.setNombre("Sucursal Carlos Paz");
        suc4.setDomicilio(domCarlosPaz);

        Empresa empresa1 = new Empresa();
        empresa1.setNombre("Empresa Uno S.A.");
        empresa1.setCuil("20-11111111-3");
        empresa1.agregarSucursal(suc1);
        empresa1.agregarSucursal(suc2);

        Empresa empresa2 = new Empresa();
        empresa2.setNombre("Empresa Dos S.R.L.");
        empresa2.setCuil("30-22222222-7");
        empresa2.agregarSucursal(suc3);
        empresa2.agregarSucursal(suc4);

        empresas.add(empresa1);
        empresas.add(empresa2);

        System.out.println("TODAS LAS EMPRESAS");
        mostrarTodasEmpresas();

        long idBuscado = empresa1.getId();
        System.out.println("\nBuscar empresa por ID: " + idBuscado);
        buscarEmpresaPorId(idBuscado).ifPresent(System.out::println);

        System.out.println("\nBuscar empresa por nombre: Empresa Dos S.R.L.");
        buscarEmpresaPorNombre("Empresa Dos S.R.L.").ifPresent(System.out::println);

        System.out.println("\nActualizar CUIL de Empresa Uno S.A.");
        boolean actualizado = actualizarCuilPorId(empresa1.getId(), "20-99999999-1");
        System.out.println("Actualizado: " + actualizado);
        buscarEmpresaPorId(empresa1.getId()).ifPresent(System.out::println);

        System.out.println("\nEliminar Empresa Dos S.R.L. por ID");
        boolean eliminado = eliminarEmpresaPorId(empresa2.getId());
        System.out.println("Eliminado: " + eliminado);

        System.out.println("\nMPRESAS DESPUÉS DE LA ELIMINACIÓN");
        mostrarTodasEmpresas();
    }



    private static void mostrarTodasEmpresas() {
        empresas.forEach(System.out::println);
    }

    private static Optional<Empresa> buscarEmpresaPorId(long id) {
        return empresas.stream().filter(e -> e.getId() == id).findFirst();
    }

    private static Optional<Empresa> buscarEmpresaPorNombre(String nombre) {
        return empresas.stream().filter(e -> e.getNombre().equalsIgnoreCase(nombre)).findFirst();
    }

    private static boolean actualizarCuilPorId(long id, String nuevoCuil) {
        Optional<Empresa> opt = buscarEmpresaPorId(id);
        if (opt.isPresent()) {
            opt.get().setCuil(nuevoCuil);
            return true;
        }
        return false;
    }

    private static boolean eliminarEmpresaPorId(long id) {
        Optional<Empresa> opt = buscarEmpresaPorId(id);
        return opt.filter(empresas::remove).isPresent();
    }
}
