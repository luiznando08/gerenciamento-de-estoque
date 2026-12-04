package org.example.api_stockmanager.controller;


import org.example.api_stockmanager.model.Movimentacao;
import org.example.api_stockmanager.repository.MovimentacaoRepository;
import org.example.api_stockmanager.service.MovimentacaoService;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/Movimentacao")
@CrossOrigin(origins = "*")

public class MovimentacaoController {


    private final MovimentacaoRepository movimentacaoRepository;
    private final MovimentacaoService movimentacaoService;

    public MovimentacaoController(MovimentacaoRepository movimentacaoRepository, MovimentacaoService movimentacaoService) {
        this.movimentacaoRepository = movimentacaoRepository;
        this.movimentacaoService = movimentacaoService;
    }

    @GetMapping
    public List<Movimentacao> listarMovimentacao() {
        return movimentacaoRepository.findAllByOrderByDataDesc();
    }

    @PostMapping
    public Movimentacao cadastrarMovimentacao(@RequestBody Movimentacao movimentacao){
        return movimentacaoService.registrar(movimentacao);
    }
    @GetMapping("/produto/{id}")
    public List<Movimentacao> listarPorProduto(@PathVariable Long id) {
        return movimentacaoRepository.findByProdutoId(id);
    }

    @GetMapping("/tipo/{tipo}")
    public List<Movimentacao> listarPorProduto(@PathVariable String tipo) {
        return movimentacaoRepository.findByTipo(tipo);
    }
    @GetMapping("/periodo")
    public List<Movimentacao> listarPorPeriodo(
            @RequestParam LocalDateTime inicio,
            @RequestParam LocalDateTime fim) {

        return movimentacaoRepository.findByDataBetween(inicio, fim);
    }
}
