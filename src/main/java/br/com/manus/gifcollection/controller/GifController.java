package br.com.manus.gifcollection.controller;

import br.com.manus.gifcollection.model.Gif;
import br.com.manus.gifcollection.repository.GifRepository;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.time.LocalDateTime;
import java.util.Optional;

@Controller
@RequestMapping("/gifs")
public class GifController {

    @Autowired
    private GifRepository gifRepository;

    // 1. LISTAR TODOS (Index)
    @GetMapping
    public String listarGifs(Model model) {
        model.addAttribute("gifs", gifRepository.findAll());
        return "gif/listagem"; // Corresponde a src/main/resources/templates/gif/listagem.html
    }

    // 2. FORMULÁRIO DE CADASTRO (Create)
    @GetMapping("/novo")
    public String novoGif(Model model) {
        model.addAttribute("gif", new Gif());
        return "gif/cadastro"; // Corresponde a src/main/resources/templates/gif/cadastro.html
    }

    // 2. SALVAR NOVO GIF
    @PostMapping("/salvar")
    public String salvarGif(@Valid Gif gif, BindingResult result, RedirectAttributes attributes) {
        if (result.hasErrors()) {
            return "gif/cadastro";
        }
        
        // Garante que a data de criação seja definida apenas no primeiro salvamento
        if (gif.getId() == null) {
            gif.setDataCriacao(LocalDateTime.now());
        }
        
        gifRepository.save(gif);
        attributes.addFlashAttribute("mensagem", "GIF salvo com sucesso!");
        return "redirect:/gifs";
    }

    // 3. FORMULÁRIO DE EDIÇÃO (Edit)
    @GetMapping("/editar/{id}")
    public String editarGif(@PathVariable("id") Long id, Model model) {
        Optional<Gif> gif = gifRepository.findById(id);
        if (gif.isEmpty()) {
            throw new IllegalArgumentException("GIF inválido:" + id);
        }
        model.addAttribute("gif", gif.get());
        return "gif/edicao"; // Corresponde a src/main/resources/templates/gif/edicao.html
    }
    
    // 3. ATUALIZAR GIF
    @PostMapping("/atualizar/{id}")
    public String atualizarGif(@PathVariable("id") Long id, @Valid Gif gif, BindingResult result, RedirectAttributes attributes) {
        if (result.hasErrors()) {
            return "gif/edicao";
        }
        
        // Garante que o ID e a dataCriacao original sejam mantidos
        gif.setId(id);
        gifRepository.findById(id).ifPresent(existingGif -> gif.setDataCriacao(existingGif.getDataCriacao()));
        
        gifRepository.save(gif);
        attributes.addFlashAttribute("mensagem", "GIF atualizado com sucesso!");
        return "redirect:/gifs";
    }

    // 4. VISUALIZAR DETALHES (View)
    @GetMapping("/detalhes/{id}")
    public String detalhesGif(@PathVariable("id") Long id, Model model) {
        Optional<Gif> gif = gifRepository.findById(id);
        if (gif.isEmpty()) {
            throw new IllegalArgumentException("GIF inválido:" + id);
        }
        model.addAttribute("gif", gif.get());
        return "gif/detalhes"; // Corresponde a src/main/resources/templates/gif/detalhes.html
    }
    
    // EXCLUIR
    @GetMapping("/excluir/{id}")
    public String excluirGif(@PathVariable("id") Long id, RedirectAttributes attributes) {
        Optional<Gif> gif = gifRepository.findById(id);
        if (gif.isEmpty()) {
            throw new IllegalArgumentException("GIF inválido:" + id);
        }
        gifRepository.delete(gif.get());
        attributes.addFlashAttribute("mensagem", "GIF excluído com sucesso!");
        return "redirect:/gifs";
    }
}
