package com.tienda.service;

import com.tienda.domain.Categoria;
import com.tienda.repository.CategoriaRepository;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class CategoriaService {
    
    //Permite crear una unica instancia de CatReposi, y la crea automaticamente
        @Autowired
        private CategoriaRepository CategoriaRepository;
        
        @Transactional (readOnly = true)
        public List<Categoria> getCategorias (boolean activo) {
            if (activo) {//Sólo activos...
                return CategoriaRepository.findByActivoTrue() ;
            }
            return CategoriaRepository.findAll ();
}
}
//de linea 1 a 22 semana 3 filmina 13
@Transactional(readOnly = true)
public Optional<Categoria> getCategoria(Integer idCategoria) {
    return categoriaRepository.findById(idCategoria);
}

@Autowired
private FirebaseStorageService firebaseStorageService;

@Transactional
public void save(Categoria categoria, MultipartFile imagenFile) {

    categoria = categoriaRepository.save(categoria);

    if (!imagenFile.isEmpty()) {
        try {
            String rutaImagen = firebaseStorageService.uploadImage(
                    imagenFile,"categorias",
                    categoria.getIdCategoria());
            categoria.setRutaImagen(rutaImagen);
            ategoriaRepository.save(categoria);

        } catch c(IOException e) {
        }
    }
}

@Transactional
public void delete(Integer idCategoria) {
    // Verifica si la categoria existe antes de intentar eliminarla
    if (!categoriaRepository.existsById(idCategoria)) {
        // Lanza una excepcion para indicar que el usuario o la categoria no existe.
        throw new IllegalArgumentException("La categoria con ID " + idCategoria + " no existe.");
    }

    try {
        categoriaRepository.deleteById(idCategoria);
    } catch (DataIntegrityViolationException e) {
        // Lanza una excepcion para encapsular el problema de integridad de datos
        throw new IllegalStateException("No se puede eliminar la categoria. Tiene datos asociados.",e);
    }
}
// de la linea 26 a la 71, semana 4, filmina 16