package com.aprendec.model;

public class Nomina {

    private int idNomina;
    private String dniEmpleado;
    private int sueldo;
    private String nombreEmpleado;

    public Nomina() {}

    public Nomina(int idNomina, String dniEmpleado, int sueldo, String nombreEmpleado) {
        this.idNomina = idNomina;
        this.dniEmpleado = dniEmpleado;
        this.sueldo = sueldo;
        this.nombreEmpleado = nombreEmpleado;
    }

    public int getIdNomina() {
        return idNomina;
    }

    public void setIdNomina(int idNomina) {
        this.idNomina = idNomina;
    }

    public String getDniEmpleado() {
        return dniEmpleado;
    }

    public void setDniEmpleado(String dniEmpleado) {
        this.dniEmpleado = dniEmpleado;
    }

    public int getSueldo() {
        return sueldo;
    }

    public void setSueldo(int sueldo) {
        this.sueldo = sueldo;
    }

    public String getNombreEmpleado() {
        return nombreEmpleado;
    }

    public void setNombreEmpleado(String nombreEmpleado) {
        this.nombreEmpleado = nombreEmpleado;
    }

    @Override
    public String toString() {
        return "Nomina [idNomina=" + idNomina + ", dniEmpleado=" + dniEmpleado +
               ", nombreEmpleado=" + nombreEmpleado + ", sueldo=" + sueldo + "]";
    }
}
