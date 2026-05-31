package ec.edu.ups.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Instructor {

    @Id
    private int idInstructor;

    private String nombre;
    private String especialidad;
    private String correo;

    public Instructor() {
    }

    public Instructor(int idInstructor, String nombre,
                      String especialidad, String correo) {
        this.idInstructor = idInstructor;
        this.nombre = nombre;
        this.especialidad = especialidad;
        this.correo = correo;
    }

    public int getIdInstructor() {
        return idInstructor;
    }

    public void setIdInstructor(int idInstructor) {
        this.idInstructor = idInstructor;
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

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }
}