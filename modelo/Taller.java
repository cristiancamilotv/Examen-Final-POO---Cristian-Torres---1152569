package modelo;

import java.util.ArrayList;

/**
 * Clase contenedora del sistema: implemente aqui la logica.
 * Use ArrayList para guardar los objetos. Cree en el paquete modelo las demas clases que necesite.
 * NO cambie el nombre ni los parametros de estos metodos: el controlador los usa tal cual.
 */
public class Taller {
    private ArrayList<Mecanico> mecanicos;
    private ArrayList<Orden> ordenes;
    private int consecutivo = 0;

    public Taller() {
        mecanicos = new ArrayList();
        ordenes = new ArrayList();
    }
    
    // RF1. Mecanicos - boton "Registrar mecanico"
    public Mecanico buscarMecanico(String codigo){
        
        for(Mecanico m: mecanicos){
            System.out.println("prueba: "+m.getCodigo());
            if(m != null && m.getCodigo().equalsIgnoreCase(codigo))return m;
        }
        return null;
    }
    public Mecanico buscarMecanicoEspecial(String especialidad){
        for(Mecanico m: mecanicos){
            if(m != null && m.getEspecialidad().equalsIgnoreCase(especialidad))return m;
        }
        return null;
    }
    public Mecanico buscarMenosOrden(String especialidad){
        Mecanico menor = new Mecanico();
        int mayor = 0;
        for(Mecanico m: mecanicos){
            if(m != null && m.getEspecialidad().equalsIgnoreCase(especialidad)){
               if(m.getMaxOrdenes()>mayor){
                   mayor = m.getMaxOrdenes();
               }
               else{
               menor = m;
               return menor;
               }
            }
        }
        return null;
    }
    public Orden buscarOrden(String placa){
        for(Orden o: ordenes){
            if(o != null && o.getPlaca().equalsIgnoreCase(placa))return o;
        }
        return null;
    }
    public String registrarMecanico(String codigo, String nombre, String especialidad, String nivel, int maxOrdenes) {
        if(nombre.isEmpty() || codigo.isEmpty()){
            return "ERROR: Tanto el codigo como el nombre son obligatorios";
        }
        else if(buscarMecanico(codigo) != null){
            return "ERROR: Ese codigo ya se encuentra registrado";
        }
        else if(maxOrdenes >8 || maxOrdenes<1){
            return "ERROR: El maximo de ordenes va de 1 a 8";
        }
        Mecanico mecanico = new Mecanico(codigo, nombre, especialidad, nivel, maxOrdenes);
        mecanico.setEstado("ASIGNADO");
        mecanicos.add(mecanico);
        System.out.println("Prueba: "+mecanicos.get(0));
        return "REGISTRO DE MECANICO \n"+mecanico;
    }
    // RF1. Mecanicos - boton "Ver estado"
    public String verEstado() {
        return "verEstado: sin implementar";
    }
    // RF2. Registrar orden - boton "Registrar orden"
    public String registrarOrden(String placa, String cliente, int cilindraje, String especialidad) {
        if(placa.isEmpty() || cliente.isEmpty()){
            return "ERROR: La placa y el cliente son obligatorios";
        }
        else if(cilindraje >1500 || cilindraje <50){
            return "ERROR: El cilindraje va de 50 a 1500 cc";
        }
        else if(buscarOrden(placa) != null ){
            return "ERROR: Una moto no puede tener otra orden vigente";
        }
        else if(buscarMecanico(especialidad).getEstado().equalsIgnoreCase("DISPONIBLE") && buscarMecanico(especialidad).getMaxOrdenes()<8 && buscarMenosOrden(especialidad)!= null){
            if(cilindraje > 600){
                if(buscarMenosOrden(especialidad).getNivel().equalsIgnoreCase("SENIOR")){
            Orden orden = new Orden(placa, cliente, cilindraje, especialidad);
            orden.setMecanico(buscarMenosOrden(especialidad));
            orden.setEstado("ASIGNADA");
            consecutivo ++;
            orden.setConsecutivo(consecutivo);
            ordenes.add(orden);
            return "REGISTRO DE ORDENES\n"+orden;
                }
            }
            else{
                return "ERROR: No hay ningun mecanico SENIOR que pueda atender la moto";
            }
            Orden orden = new Orden(placa, cliente, cilindraje, especialidad);
            orden.setMecanico(buscarMenosOrden(especialidad));
            orden.setEstado("ASIGNADA");
            consecutivo ++;
            orden.setConsecutivo(consecutivo);
            Mecanico m = buscarMenosOrden(especialidad);
            ordenes.add(orden);
            return "REGISTRO DE ORDENES\n"+orden;
        }
        return "ERROR DESCONOCIDO";
    }
    // RF3. Incapacidad de mecanico - boton "Registrar incapacidad"
    public String incapacitarMecanico(String codigo) {
        return "incapacitarMecanico: sin implementar";
    }
}
