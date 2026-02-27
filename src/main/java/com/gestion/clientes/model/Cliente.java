// Define el paquete donde se encuentra la entidad Cliente
// Las entidades representan tablas de la base de datos
package com.gestion.clientes.model;

// Importa todas las anotaciones necesarias de JPA (Jakarta Persistence API)
// Permiten mapear la clase Java con una tabla en la base de datos
import jakarta.persistence.*;

// Indica que esta clase es una ENTIDAD JPA
// Es decir, se convertirá en una tabla en la base de datos
@Entity

// Define el nombre real de la tabla en la base de datos
// En este caso, la tabla se llamará "clientes"
@Table(name = "clientes")
public class Cliente {

    // Marca este atributo como la clave primaria (PRIMARY KEY)
    @Id

    // Indica que el valor del ID se genera automáticamente
    // IDENTITY = autoincremental (MySQL, SQL Server, etc.)
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Columna que almacena el nombre del cliente
    private String nombre;

    // Columna que almacena el apellido del cliente
    private String apellido;

    // Columna que almacena el correo electrónico del cliente
    private String email;

    // ============================
    // MÉTODOS GET Y SET
    // ============================

    // Retorna el valor del ID del cliente
    public Long getId() {
        return id;
    }

    // Retorna el nombre del cliente
    public String getNombre() {
        return nombre;
    }

    // Asigna un valor al nombre del cliente
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    // Retorna el apellido del cliente
    public String getApellido() {
        return apellido;
    }

    // Asigna un valor al apellido del cliente
    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    // Retorna el email del cliente
    public String getEmail() {
        return email;
    }

    // Asigna un valor al email del cliente
    public void setEmail(String email) {
        this.email = email;
    }
}
