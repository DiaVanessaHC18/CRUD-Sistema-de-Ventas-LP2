package pe.edu.upeu.sisventas1.service;

import pe.edu.upeu.sisventas1.dto.CategoriaDTO;

import java.util.List;

public interface CategoriaService {
    public List<CategoriaDTO> listar();
    public CategoriaDTO guardar(CategoriaDTO categoriaDTO);
    public CategoriaDTO buscar(Long id);
    public CategoriaDTO editar(CategoriaDTO categoriaDTO);
    public void borrar(Long id);


}
