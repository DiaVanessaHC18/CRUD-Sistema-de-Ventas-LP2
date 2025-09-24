package pe.edu.upeu.sisventas1.service;

import pe.edu.upeu.sisventas1.dto.PagoDTO;

import java.util.List;

public interface PagoService {
    List<PagoDTO> listar();
    PagoDTO buscarPorId(Long id);
    PagoDTO guardar(PagoDTO pagoDTO);
    PagoDTO actualizar(Long id,PagoDTO pagoDTO);
    void eliminar(Long id);
}
