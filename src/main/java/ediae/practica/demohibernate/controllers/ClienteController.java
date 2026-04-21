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

    @PostMapping("/clientes")
    public ClienteDTO createCliente(@RequestBody ClientePostDTO clienteDTO) {
        return ClienteDTO.fromModel(clienteService.createCliente(ClienteModel.fromPostDTO(clienteDTO)));
    }




}
