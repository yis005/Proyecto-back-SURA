// Define el paquete donde se encuentra este controlador.
// Sirve para organizar el proyecto por capas (controller, model, repository, etc.)
package com.gestion.clientes.controller;

// Importa la interfaz List para manejar colecciones de objetos
import java.util.List;

// Importa la entidad Cliente (modelo de la base de datos)
import com.gestion.clientes.model.Cliente;

// Importa el repositorio que permite acceder a la base de datos
import com.gestion.clientes.repository.ClienteRepository;

// Importa la excepción personalizada para manejar errores 404
import com.gestion.clientes.exception.ResourceNotFoundException;

// Importaciones de anotaciones de Spring para construir la API REST
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

// Indica que esta clase es un controlador REST
// Spring la detecta automáticamente y expone métodos como servicios HTTP
@RestController

// Define la ruta base para todos los endpoints de este controlador
// Ejemplo: http://localhost:8080/api/v1/clientes|
@RequestMapping("/api/v1/clientes")

// Permite peticiones desde cualquier origen (CORS)
// Útil cuando el frontend está en otro servidor o puerto
@CrossOrigin(origins = "*")
public class ClienteController {

    // Repositorio para acceder a la tabla clientes en la base de datos
    private final ClienteRepository clienteRepository;

    // Constructor con inyección de dependencias
    // Spring inyecta automáticamente el repositorio
    public ClienteController(ClienteRepository clienteRepository) {
        this.clienteRepository = clienteRepository;
    }

    // ============================
    // LISTAR TODOS LOS CLIENTES
    // ============================

    // Atiende peticiones HTTP GET
    // Ejemplo: GET /api/v1/clientes
    @GetMapping
    public List<Cliente> listarClientes() {

        // Retorna todos los registros de la tabla clientes
        return clienteRepository.findAll();
    }

    // ============================
    // CREAR UN NUEVO CLIENTE
    // ============================

    // Atiende peticiones HTTP POST
    // Ejemplo: POST /api/v1/clientes
    @PostMapping
    public Cliente crearCliente(@RequestBody Cliente cliente) {

        // Guarda el cliente recibido en el cuerpo de la petición
        // y retorna el cliente guardado
        return clienteRepository.save(cliente);
    }

    // ============================
    // BUSCAR CLIENTE POR ID
    // ============================

    // Atiende peticiones HTTP GET con un ID en la URL
    // Ejemplo: GET /api/v1/clientes/5
    @GetMapping("/{id}")
    public Cliente obtenerCliente(@PathVariable Long id) {

        // Busca el cliente por ID
        // Si no existe, lanza una excepción 404
        return clienteRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Cliente no existe con id: " + id
                        )
                );
    }

    // ============================
    // ACTUALIZAR CLIENTE
    // ============================

    // Atiende peticiones HTTP PUT
    // Ejemplo: PUT /api/v1/clientes/5
    @PutMapping("/{id}")
    public Cliente actualizarCliente(
            @PathVariable Long id,
            @RequestBody Cliente datos) {

        // Busca el cliente en la base de datos
        // Si no existe, lanza excepción
        Cliente cliente = clienteRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Cliente no existe con id: " + id
                        )
                );

        // Actualiza los campos del cliente existente
        cliente.setNombre(datos.getNombre());
        cliente.setApellido(datos.getApellido());
        cliente.setEmail(datos.getEmail());

        // Guarda los cambios en la base de datos
        return clienteRepository.save(cliente);
    }

    // ============================
    // ELIMINAR CLIENTE
    // ============================

    // Atiende peticiones HTTP DELETE
    // Ejemplo: DELETE /api/v1/clientes/5
    @DeleteMapping("/{id}")
    public void eliminarCliente(@PathVariable Long id) {

        // Busca el cliente por ID
        // Si no existe, lanza excepción
        Cliente cliente = clienteRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Cliente no existe con id: " + id
                        )
                );

        // Elimina el cliente de la base de datos
        clienteRepository.delete(cliente);
    }
}
