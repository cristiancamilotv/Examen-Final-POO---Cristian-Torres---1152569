/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author ufps
 */
public class Orden {
    private int consecutivo , cilindraje;
    private String placa, cliente, especialidad, estado;
    private Mecanico mecanico;

    public Orden(String placa, String cliente, int cilindraje, String especialidad) {
        this.consecutivo = 0;
        this.placa = placa;
        this.cliente = cliente;
        this.cilindraje = cilindraje;
        this.especialidad = especialidad;
    }

    public Orden() {
    }

    public int getConsecutivo() {
        return consecutivo;
    }

    public void setConsecutivo(int consecutivo) {
        this.consecutivo = consecutivo;
    }

    public String getPlaca() {
        return placa;
    }

    public void setPlaca(String placa) {
        this.placa = placa;
    }

    public String getCliente() {
        return cliente;
    }

    public void setCliente(String cliente) {
        this.cliente = cliente;
    }

    public int getCilindraje() {
        return cilindraje;
    }

    public void setCilindraje(int cilindraje) {
        this.cilindraje = cilindraje;
    }

    public String getEspecialidad() {
        return especialidad;
    }

    public void setEspeciadlidad(String especialidad) {
        this.especialidad = especialidad;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public Mecanico getMecanico() {
        return mecanico;
    }

    public void setMecanico(Mecanico mecanico) {
        this.mecanico = mecanico;
    }

    public String toString(){
        return "Orden No: "+consecutivo+"Placa: "+placa+" Cliente: "+cliente+" Cilindraje: "+cilindraje+" Especialidad: "+especialidad+" Mecanico asignado: "+mecanico.getNombre();
    }
}
