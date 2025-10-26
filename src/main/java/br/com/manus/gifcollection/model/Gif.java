package br.com.manus.gifcollection.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import java.time.LocalDateTime;

@Entity
@Data
public class Gif {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "O título é obrigatório")
    private String titulo;

    @NotBlank(message = "A URL é obrigatória")
    private String url;

    private String tags;

    private String descricaoConteudo;

    private String tamanhoArquivo;

    private String dimensoes;

    @NotNull(message = "A data de criação é obrigatória")
    private LocalDateTime dataCriacao;
    
    private LocalDateTime dataUpload;

    // Construtor padrão necessário para JPA
    public Gif() {
        this.dataCriacao = LocalDateTime.now();
    }
}
