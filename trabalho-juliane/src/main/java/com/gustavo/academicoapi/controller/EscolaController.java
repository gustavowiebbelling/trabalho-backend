package com.gustavo.academicoapi.controller;

import com.gustavo.academicoapi.domain.*;
import com.gustavo.academicoapi.dto.*;
import com.gustavo.academicoapi.service.EscolaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class EscolaController {

    @Autowired private EscolaService service;

    // --- ALUNO ---
    @PostMapping("/aluno")
    public ResponseEntity<Aluno> criarAluno(@RequestBody Aluno aluno) {
        return ResponseEntity.ok(service.salvarAluno(aluno));
    }

    @GetMapping("/aluno/{id}")
    public ResponseEntity<Aluno> buscarAluno(@PathVariable Long id) {
        return ResponseEntity.ok(service.buscarAluno(id));
    }

    @GetMapping("/aluno/todos")
    public ResponseEntity<List<Aluno>> listarAlunos() {
        return ResponseEntity.ok(service.listarAlunos());
    }

    // --- PROFESSOR ---
    @PostMapping("/professor")
    public ResponseEntity<Professor> criarProfessor(@RequestBody Professor p) {
        return ResponseEntity.ok(service.salvarProfessor(p));
    }

    // --- DISCIPLINA ---
    @PostMapping("/disciplina")
    public ResponseEntity<Disciplina> criarDisciplina(@RequestBody Disciplina d) {
        return ResponseEntity.ok(service.salvarDisciplina(d));
    }

    @GetMapping("/disciplina/todas")
    public ResponseEntity<List<Disciplina>> listarDisciplinas() {
        return ResponseEntity.ok(service.listarDisciplinas());
    }

    // --- MATRÍCULA  ---
    @PostMapping("/matricula/aluno/{idAluno}/disciplina/{idDisc}")
    public ResponseEntity<Void> matricular(@PathVariable Long idAluno, @PathVariable Long idDisc) {
        service.matricularAluno(idAluno, idDisc);
        return ResponseEntity.ok().build();
    }

    // --- NOTAS E FALTAS ---
    @PutMapping("/aluno/{idAluno}/disciplina/{idDisc}/1bim")
    public ResponseEntity<AlunoDisciplina> notas1Bim(@PathVariable Long idAluno, @PathVariable Long idDisc, @RequestBody NotaFalta1BimDTO dto) {
        return ResponseEntity.ok(service.atualizar1Bim(idAluno, idDisc, dto));
    }

    @PutMapping("/aluno/{idAluno}/disciplina/{idDisc}/2bim")
    public ResponseEntity<AlunoDisciplina> notas2Bim(@PathVariable Long idAluno, @PathVariable Long idDisc, @RequestBody NotaFalta2BimDTO dto) {
        return ResponseEntity.ok(service.atualizar2Bim(idAluno, idDisc, dto));
    }

    // --- BOLETIM ---
    @GetMapping("/aluno/{id}/boletim")
    public ResponseEntity<List<BoletimDTO>> verBoletim(@PathVariable Long id) {
        return ResponseEntity.ok(service.gerarBoletim(id));
    }

    // --- AULAS ---
    @PostMapping("/aula/disciplina/{idDisc}")
    public ResponseEntity<AulasDadas> criarAula(@PathVariable Long idDisc, @RequestBody AulaDadaDTO dto) {
        return ResponseEntity.ok(service.registrarAula(idDisc, dto));
    }

    @PostMapping("/auladada/{idAula}")
    public ResponseEntity<Void> registrarPresenca(@PathVariable Long idAula, @RequestBody List<RegistroPresencaDTO> lista) {
        service.registrarPresencas(idAula, lista);
        return ResponseEntity.ok().build();
    }
}