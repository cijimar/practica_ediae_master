package ediae.practica.demohibernate.services;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import ediae.practica.demohibernate.entities.ClienteEntity;

import ediae.practica.demohibernate.repositories.ClientesRepository;

@Service
public class ClienteService {

    @Autowired
    private ClientesRepository clientesRepository;

    public List<ClienteModel> getAllClientes() {
        // Lógica para obtener todos los clientes
        return clientesRepository.findAll().stream()
                .map(ClienteModel::fromEntity)
                .toList();
                }

    public ClienteModel getClienteById(Long id) {
        // Lógica para obtener un cliente por ID
        return clientesRepository.findById(id)
                .map(ClienteModel::fromEntity)
                .orElse(null);
    }

    public ClienteModel createCliente(ClienteModel cliente) {
        ClienteEntity clienteEntity = new ClienteEntity();
        clienteEntity.setNombre(cliente.getNombre());
        clienteEntity.setEmail(cliente.getEmail());

        // Lógica para crear un cliente
        return ClienteModel.fromEntity(clientesRepository.save(clienteEntity));
    }

    public ClienteModel updateCliente(Long id, ClienteModel cliente) {
        // Lógica para actualizar un cliente
        /*return clienteRepository.findById(id)
                .map(existingCliente -> {
                    existingCliente.setNombre(cliente.getNombre());
                    existingCliente.setEmail(cliente.getEmail());
                    return ClienteModel.fromEntity(clienteRepository.save(existingCliente));
                })
                .orElse(null);*/

        Optional<ClienteEntity> optionalCliente = clientesRepository.findById(id);
        if (optionalCliente.isPresent()) {
            ClienteEntity clienteEntity = optionalCliente.get();
            clienteEntity.setNombre(cliente.getNombre());
            clienteEntity.setEmail(cliente.getEmail());
            return ClienteModel.fromEntity(clientesRepository.save(clienteEntity));
        } else {
            return null; // O lanzar una excepción personalizada
        }
    }

    public void deleteCliente(Long id) {
        // Lógica para eliminar un cliente
        clientesRepository.deleteById(id);
    }

    

}
