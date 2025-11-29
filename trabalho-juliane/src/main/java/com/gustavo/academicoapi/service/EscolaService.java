package com.gustavo.academicoapi.service;

import com.gustavo.academicoapi.domain.*;
import com.gustavo.academicoapi.dto.*;
import com.gustavo.academicoapi.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
public class EscolaService {

    @Autowired private AlunoRepository alunoRepo;
    @Autowired private DisciplinaRepository disciplinaRepo;
    @Autowired private AlunoDisciplinaRepository alunoDiscRepo;
    @Autowired private AulasDadasRepository aulasRepo;
    @Autowired private AulasDadasPresencasRepository presencasRepo;
    @Autowired private ProfessorRepository profRepo;

    // --- ALUNO ---
    public Aluno salvarAluno(Aluno aluno) {
        return alunoRepo.save(aluno); }

    public Aluno buscarAluno(Long id) {
        return alunoRepo.findById(id).orElseThrow(() -> new RuntimeException("Aluno não encontrado"));
    }

    public List<Aluno> listarAlunos() {
        return alunoRepo.findAll(); }

    // --- PROFESSOR ---
    public Professor salvarProfessor(Professor p) {
        return profRepo.save(p); }

    // --- DISCIPLINA ---
    public Disciplina salvarDisciplina(Disciplina disciplina) {
        return disciplinaRepo.save(disciplina); }

    public List<Disciplina> listarDisciplinas() {
        return disciplinaRepo.findAll(); }

    // --- MATRÍCULA ---
    public void matricularAluno(Long idAluno, Long idDisciplina) {
        Aluno a = buscarAluno(idAluno);
        Disciplina d = disciplinaRepo.findById(idDisciplina).orElseThrow(() -> new RuntimeException("Disciplina não encontrada"));

        AlunoDisciplina ad = new AlunoDisciplina();
        ad.setAluno(a);
        ad.setDisciplina(d);
        ad.setMatriculado(true);
        ad.setSituacao(SituacaoAluno.EM_CURSO);

        alunoDiscRepo.save(ad);
    }

    // --- NOTAS E FALTAS ---
    public AlunoDisciplina atualizar1Bim(Long idAluno, Long idDisc, NotaFalta1BimDTO dto) {
        AlunoDisciplina ad = alunoDiscRepo.findByAlunoIdAndDisciplinaId(idAluno, idDisc)
                .orElseThrow(() -> new RuntimeException("Matrícula não encontrada"));

        if(dto.getNota1Bim() != null) ad.setNota1Bim(dto.getNota1Bim());
        if(dto.getFaltas1Bim() != null) ad.setFaltas1Bim(dto.getFaltas1Bim());

        return alunoDiscRepo.save(ad);
    }

    @Transactional
    public AlunoDisciplina atualizar2Bim(Long idAluno, Long idDisc, NotaFalta2BimDTO dto) {
        AlunoDisciplina ad = alunoDiscRepo.findByAlunoIdAndDisciplinaId(idAluno, idDisc)
                .orElseThrow(() -> new RuntimeException("Matrícula não encontrada"));

        if(dto.getNota2Bim() != null) ad.setNota2Bim(dto.getNota2Bim());
        if(dto.getFaltas2Bim() != null) ad.setFaltas2Bim(dto.getFaltas2Bim());

        // Lógica de Aprovação Automática
        if (ad.getNota1Bim() != null && ad.getNota2Bim() != null) {
            double media = (ad.getNota1Bim() + ad.getNota2Bim()) / 2.0;

            // Critério: Média >= 6.0
            if (media >= 6.0) {
                ad.setSituacao(SituacaoAluno.APROVADO);
                ad.setMatriculado(false); // Encerra a matéria
            } else {
                ad.setSituacao(SituacaoAluno.REPROVADO);
                ad.setMatriculado(true); // reprovação
            }
        }
        return alunoDiscRepo.save(ad);
    }

    // --- BOLETIM ---
    public List<BoletimDTO> gerarBoletim(Long idAluno) {
        List<AlunoDisciplina> materias = alunoDiscRepo.findByAlunoId(idAluno);
        List<BoletimDTO> boletim = new ArrayList<>();

        for (AlunoDisciplina ad : materias) {
            BoletimDTO dto = new BoletimDTO();
            dto.setNomeDisciplina(ad.getDisciplina().getDescricao());
            dto.setNota1Bim(ad.getNota1Bim());
            dto.setNota2Bim(ad.getNota2Bim());

            int totalFaltas = (ad.getFaltas1Bim() != null ? ad.getFaltas1Bim() : 0) +
                    (ad.getFaltas2Bim() != null ? ad.getFaltas2Bim() : 0);
            dto.setTotalFaltas(totalFaltas);

            if(ad.getNota1Bim() != null && ad.getNota2Bim() != null) {
                dto.setMediaFinal((ad.getNota1Bim() + ad.getNota2Bim()) / 2.0);
            }

            dto.setSituacao(ad.getSituacao());
            dto.setMatriculado(ad.getMatriculado());

            boletim.add(dto);
        }
        return boletim;
    }

    // --- AULAS E PRESENÇA ---
    public AulasDadas registrarAula(Long idDisc, AulaDadaDTO dto) {
        Disciplina d = disciplinaRepo.findById(idDisc).orElseThrow(() -> new RuntimeException("Disciplina não encontrada"));

        AulasDadas aula = new AulasDadas();
        aula.setDisciplina(d);
        aula.setData(dto.getData());
        aula.setObservacoes(dto.getObservacoes());

        return aulasRepo.save(aula);
    }

    @Transactional
    public void registrarPresencas(Long idAula, List<RegistroPresencaDTO> listaPresenca) {
        AulasDadas aula = aulasRepo.findById(idAula)
                .orElseThrow(() -> new RuntimeException("Aula não encontrada"));

        for (RegistroPresencaDTO p : listaPresenca) {
            Aluno a = buscarAluno(p.getAlunoId());

            AulasDadasPresencas presenca = new AulasDadasPresencas();
            presenca.setAulaDada(aula);
            presenca.setAluno(a);
            presenca.setFalta(p.getFalta());

            presencasRepo.save(presenca);
        }
    }
}