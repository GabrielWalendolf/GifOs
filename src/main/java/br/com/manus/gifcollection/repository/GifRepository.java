package br.com.manus.gifcollection.repository;

import br.com.manus.gifcollection.model.Gif;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface GifRepository extends JpaRepository<Gif, Long> {
    // Método corrigido para usar a propriedade 'titulo' que existe no modelo Gif.java
    List<Gif> findByTituloContainingIgnoreCase(String titulo);
}
