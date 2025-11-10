package com.professorangoti.condominio.controller;

import com.professorangoti.condominio.model.Apartamento;
import com.professorangoti.condominio.repository.ApartamentoRepository;
import com.professorangoti.condominio.repository.ProprietarioRepository;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.List;

@Controller
public class ApartamentoController {

    private final ApartamentoRepository apartamentoRepository;
    private final ProprietarioRepository proprietarioRepository;

    public ApartamentoController(ApartamentoRepository apartamentoRepository, 
                               ProprietarioRepository proprietarioRepository) {
        this.apartamentoRepository = apartamentoRepository;
        this.proprietarioRepository = proprietarioRepository;
    }

    @GetMapping("/cad-apto")
    public String mostrarFormularioCadastro(Model model) {
        model.addAttribute("apartamento", new Apartamento());
        model.addAttribute("proprietarios", proprietarioRepository.findAllByOrderByNomeAsc());
        return "form_apto";
    }

    @PostMapping("/cad-apto")
    public String cadastrarApartamento(@Valid Apartamento apartamento, 
                                     BindingResult result, 
                                     Model model) {
        if (result.hasErrors()) {
            model.addAttribute("proprietarios", proprietarioRepository.findAllByOrderByNomeAsc());
            return "form_apto";
        }

        // Verificar se número da porta já existe
        if (apartamentoRepository.existsByNumeroPorta(apartamento.getNumeroPorta())) {
            result.rejectValue("numeroPorta", "error.numeroPorta", "Número da porta já cadastrado");
            model.addAttribute("proprietarios", proprietarioRepository.findAllByOrderByNomeAsc());
            return "form_apto";
        }

        apartamentoRepository.save(apartamento);
        model.addAttribute("apartamentos", apartamentoRepository.findAllWithProprietarios());
        return "rel_apto";
    }

    @GetMapping("/rel-apto")
    public String mostrarRelatorio(Model model) {
        List<Apartamento> apartamentos = apartamentoRepository.findAllWithProprietarios();
        model.addAttribute("apartamentos", apartamentos);
        return "rel_apto";
    }
}