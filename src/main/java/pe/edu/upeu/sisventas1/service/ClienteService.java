package pe.edu.upeu.sisventas1.service;

import pe.edu.upeu.sisventas1.dto.ClienteDTO;

import java.util.List;

public interface ClienteService {
    List<ClienteDTO> listar();
    ClienteDTO buscarPorId(Long id);
    ClienteDTO guardar(ClienteDTO clienteDTO);
    ClienteDTO actualizar(Long id, ClienteDTO clienteDTO);
    void eliminar(Long id);

}
