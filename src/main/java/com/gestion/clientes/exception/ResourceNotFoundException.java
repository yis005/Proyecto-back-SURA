// Define el paquete donde se encuentran las excepciones personalizadas del proyecto
// Este paquete centraliza el manejo de errores
package com.gestion.clientes.exception;

// Importa la enumeración HttpStatus
// Permite indicar códigos de estado HTTP (404, 500, 200, etc.)
import org.springframework.http.HttpStatus;

// Importa la anotación ResponseStatus
// Sirve para asociar una excepción con un código HTTP específico
import org.springframework.web.bind.annotation.ResponseStatus;

// Indica que cuando esta excepción se lance,
// la respuesta HTTP será 404 (NOT FOUND)
@ResponseStatus(HttpStatus.NOT_FOUND)
public class ResourceNotFoundException extends RuntimeException {

    // Constructor de la excepción
    // Recibe un mensaje personalizado que describe el error
    public ResourceNotFoundException(String mensaje) {

        // Llama al constructor de la clase RuntimeException
        // para almacenar el mensaje del error
        super(mensaje);
    }
}



