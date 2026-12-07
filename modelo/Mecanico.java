/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author ufps
 */
public class Mecanico {
    private String codigo, nombre, especialidad, nivel;
    private String estado = "DISPONIBLE";
    private int maxOrdenes;

    public Mecanico(String codigo, String nombre, String especialidad, String nivel, int maxOrdenes) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.especialidad = especialidad;
        this.nivel = nivel;
        this.estado = "DISPONIBLE";
        this.maxOrdenes = maxOrdenes;
    }

    public Mecanico() {
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getEspecialidad() {
        return especialidad;
    }

    public void setEspecialidad(String especialidad) {
        this.especialidad = especialidad;
    }

    public String getNivel() {
        return nivel;
    }

    public void setNivel(String nivel) {
        this.nivel = nivel;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public int getMaxOrdenes() {
        return maxOrdenes;
    }

    public void setMaxOrdenes(int maxOrdenes) {
        this.maxOrdenes = maxOrdenes;
    }
    public String toString(){
        return "Nombre: "+nombre+" Codigo: "+codigo+" Especialidad: "+especialidad+" Nivel: "+nivel+" Maximo de Ordenes: "+maxOrdenes;
    }
}
