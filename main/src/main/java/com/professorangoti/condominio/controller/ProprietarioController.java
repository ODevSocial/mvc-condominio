package com.professorangoti.condominio.controller;

import com.professorangoti.condominio.model.Proprietario;
import com.professorangoti.condominio.repository.ProprietarioRepository;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.List;

@Controller
public class ProprietarioController {

    private final ProprietarioRepository proprietarioRepository;

    public ProprietarioController(ProprietarioRepository proprietarioRepository) {
        this.proprietarioRepository = proprietarioRepository;
    }

    @GetMapping("/cad-prop")
    public String mostrarFormularioCadastro(Model model) {
        model.addAttribute("proprietario", new Proprietario());
        return "form_prop";
    }

    @PostMapping("/cad-prop")
    public String cadastrarProprietario(@Valid Proprietario proprietario, 
                                      BindingResult result, 
                                      Model model) {
        if (result.hasErrors()) {
            return "form_prop";
        }

        // Verificar se telefone já existe
        if (proprietarioRepository.existsByTelefone(proprietario.getTelefone())) {
            result.rejectValue("telefone", "error.telefone", "Telefone já cadastrado");
            return "form_prop";
        }

        proprietarioRepository.save(proprietario);
        model.addAttribute("proprietarios", proprietarioRepository.findAllByOrderByNomeAsc());
        return "rel_prop";
    }

    @GetMapping("/rel-prop")
    public String mostrarRelatorio(Model model) {
        List<Proprietario> proprietarios = proprietarioRepository.findAllByOrderByNomeAsc();
        model.addAttribute("proprietarios", proprietarios);
        return "rel_prop";
    }
}