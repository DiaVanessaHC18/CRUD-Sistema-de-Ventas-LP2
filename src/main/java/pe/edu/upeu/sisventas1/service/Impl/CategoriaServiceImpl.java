package pe.edu.upeu.sisventas1.service.Impl;

import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.support.ResourceTransactionManager;
import pe.edu.upeu.sisventas1.dto.CategoriaDTO;
import pe.edu.upeu.sisventas1.entity.CategoriaEntity;
import pe.edu.upeu.sisventas1.mapper.CategoriaMapper;
import pe.edu.upeu.sisventas1.repository.CategoriaRepository;
import pe.edu.upeu.sisventas1.service.CategoriaService;

import java.util.ArrayList;
import java.util.List;

@Service
public class CategoriaServiceImpl implements CategoriaService {
    @Autowired
    private CategoriaRepository categoriaRepository;
    @Autowired
    private CategoriaMapper categoriaMapper;

    @Override
    public List<CategoriaDTO> listar() {
        List<CategoriaEntity> categorias = categoriaRepository.findAll();
        List<CategoriaDTO> categoriasDTOs = new ArrayList<>();
        for (CategoriaEntity categoriaEntity : categorias) {
            CategoriaDTO categoriaDTO = categoriaMapper.categoriaEntityACategoriaDto(categoriaEntity);
            categoriasDTOs.add(categoriaDTO);
        }
        return categoriasDTOs;
    }

    @Override
    @Transactional
    public CategoriaDTO guardar(CategoriaDTO categoriaDTO) {
        CategoriaEntity categoriaEntity = categoriaMapper.categoriaDTOACategoriaEntity(categoriaDTO);
        return categoriaMapper.categoriaEntityACategoriaDto(categoriaRepository.save(categoriaEntity));
    }

    @Override
    public CategoriaDTO buscar(Long id) {
        CategoriaEntity categoriaEntity = categoriaRepository.findById(id).orElseThrow(() -> new
                EntityNotFoundException("Categoria no encontrada"));
        return categoriaMapper.categoriaEntityACategoriaDto(categoriaEntity);

    }

    @Override
    @Transactional
    public CategoriaDTO editar(CategoriaDTO categoriaDTO) {
        CategoriaEntity categoriaEntity = categoriaRepository.findById(categoriaDTO.getId()).get();
        categoriaEntity.setNombre(categoriaDTO.getNombre());
        categoriaEntity.setDescripcion(categoriaDTO.getDescripcion());
        categoriaEntity.setCodigo(categoriaDTO.getCodigo());
        CategoriaDTO categoriaDTO1 = categoriaMapper.categoriaEntityACategoriaDto(categoriaRepository.save(categoriaEntity));
        return categoriaDTO1;
    }

    @Override
    public void borrar(Long id) {
        categoriaRepository.deleteById(id);
    }
}
