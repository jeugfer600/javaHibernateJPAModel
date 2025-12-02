package model;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "t_departamentos")
public class Departamento {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombre;

    // --- ACTUALIZACIÓN ---
    // orphanRemoval = true: Si quito un empleado de la lista, Hibernate lo borra de la BD.
    @OneToMany(mappedBy = "departamento", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Empleado> empleados = new ArrayList<>();

    public Departamento() {}

    public Departamento(String nombre) {
        this.nombre = nombre;
    }

    // Helper Method VITAL para la coherencia
    public void addEmpleado(Empleado e) {
        this.empleados.add(e);
        e.setDepartamento(this);
    }

    // Helper Method para borrar
    public void removeEmpleado(Empleado e) {
        this.empleados.remove(e);
        e.setDepartamento(null);
    }

    public Long getId() { return id; }
    public String getNombre() { return nombre; }
    public void setNombre(String n) { this.nombre = n; }
    public List<Empleado> getEmpleados() { return empleados; }
}