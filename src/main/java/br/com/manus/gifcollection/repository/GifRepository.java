package br.com.manus.gifcollection.repository;

import br.com.manus.gifcollection.model.Gif;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface GifRepository extends JpaRepository<Gif, Long> {
}
