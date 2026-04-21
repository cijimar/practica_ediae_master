package ediae.practica.demohibernate.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import ediae.practica.demohibernate.services.ClienteModel;
import ediae.practica.demohibernate.services.ClienteService;

@RestController
@RequestMapping("/api/v1/")
public class ClienteController {

    @Autowired
    private ClienteService clienteService;

    @GetMapping("/clientes")
    public List<ClienteDTO> getAllClientes() {
        return clienteService.getAllClientes().stream()
                .map(ClienteDTO::fromModel)
                .toList();
    }

    @GetMapping("/clientes/{id}")
    public ClienteDTO getClienteById(@PathVariable Long id) {
        return ClienteDTO.fromModel(clienteService.getClienteById(id));
    }

    @PostMapping("/clientes")
    public ClienteDTO createCliente(@RequestBody ClientePostDTO clienteDTO) {
        return ClienteDTO.fromModel(clienteService.createCliente(ClienteModel.fromPostDTO(clienteDTO)));
    }

    @PutMapping("/clientes/{id}")
    public ClienteDTO updateCliente(@PathVariable Long id, @RequestBody ClienteDTO clienteDTO) {      
        return ClienteDTO.fromModel(clienteService.updateCliente(id, ClienteModel.fromDTO(clienteDTO)));
    }

    @DeleteMapping("/clientes/{id}")
    public void deleteCliente(@PathVariable Long id) {
        clienteService.deleteCliente(id);
    }






}
