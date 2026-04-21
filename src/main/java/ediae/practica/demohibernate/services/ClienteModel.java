package ediae.practica.demohibernate.services;

import ediae.practica.demohibernate.controllers.ClienteDTO;
import ediae.practica.demohibernate.controllers.ClientePostDTO;
import ediae.practica.demohibernate.entities.ClienteEntity;

public class ClienteModel {
    private Long id;
    private String nombre;
    private String email;

    // Constructores
    public ClienteModel() {}

    public ClienteModel(Long id, String nombre, String email) {
        this.id = id;
        this.nombre = nombre;
        this.email = email;
    }

    // Getters y Setters
    public Long getId() { 
        return id; 
    }
    public void setId(Long id) { 
        this.id = id;
     }

    public String getNombre() { 
        return nombre; 
    }

    public void setNombre(String nombre) { 
        this.nombre = nombre; 
    }

    public String getEmail() { 
        return email; 
    }

    public void setEmail(String email) { 
        this.email = email; 
    }

    public static ClienteModel fromEntity(ClienteEntity clienteEntity) {
        return new ClienteModel(clienteEntity.getId(), clienteEntity.getNombre(), clienteEntity.getEmail());
    }

    public static ClienteModel fromDTO(ClienteDTO clienteDTO) {
        return new ClienteModel(clienteDTO.getId(), clienteDTO.getNombre(), clienteDTO.getEmail());
    }

    public static ClienteModel fromPostDTO(ClientePostDTO  clientePostDTO) {
        return new ClienteModel(null, clientePostDTO.getNombre(), clientePostDTO.getEmail());
    }

}