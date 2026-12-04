
package backend.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import java.time.LocalDate;

@Entity
@Table(name = "solicitacao")
public class Solicitacao {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_solicitacao")
    private Long idSolicitacao;

    @ManyToOne
    @JoinColumn(name = "id_estudante", nullable = false)
    private Estudante estudante;

    @ManyToOne
    @JoinColumn(name = "id_servidor_responsavel")
    private Servidor servidorResponsavel;

    @NotBlank(message = "A instituição de ensino é obrigatória")
    @Column(name = "instituicao_ensino", nullable = false, length = 150)
    private String instituicaoEnsino;

    @NotBlank(message = "O curso é obrigatório")
    @Column(nullable = false, length = 150)
    private String curso;

    @Column(name = "qtd_dia")
    private Integer qtdDia;

    @Column(name = "qtd_periodos")
    private Integer qtdPeriodos;

    @Column(name = "tipo_transporte", length = 50)
    private String tipoTransporte;

    @NotBlank(message = "O tipo de solicitação é obrigatório")
    @Column(name = "tipo_solicitacao", nullable = false, length = 30)
    private String tipoSolicitacao;

    @Column(name = "chave_pix", length = 150)
    private String chavePix;

    @Column(name = "status_solicitacao", nullable = false, length = 30)
    private String statusSolicitacao = "EM_ANALISE";

    @Column(name = "data_solicitacao", nullable = false)
    private LocalDate dataSolicitacao = LocalDate.now();

    @Column(name = "data_conclusao")
    private LocalDate dataConclusao;

    public Solicitacao() {
    }

    public Long getIdSolicitacao() {
        return idSolicitacao;
    }

    public void setIdSolicitacao(Long idSolicitacao) {
        this.idSolicitacao = idSolicitacao;
    }

    public Estudante getEstudante() {
        return estudante;
    }

    public void setEstudante(Estudante estudante) {
        this.estudante = estudante;
    }

    public Servidor getServidorResponsavel() {
        return servidorResponsavel;
    }

    public void setServidorResponsavel(Servidor servidorResponsavel) {
        this.servidorResponsavel = servidorResponsavel;
    }

    public String getInstituicaoEnsino() {
        return instituicaoEnsino;
    }

    public void setInstituicaoEnsino(String instituicaoEnsino) {
        this.instituicaoEnsino = instituicaoEnsino;
    }

    public String getCurso() {
        return curso;
    }

    public void setCurso(String curso) {
        this.curso = curso;
    }

    public Integer getQtdDia() {
        return qtdDia;
    }

    public void setQtdDia(Integer qtdDia) {
        this.qtdDia = qtdDia;
    }

    public Integer getQtdPeriodos() {
        return qtdPeriodos;
    }

    public void setQtdPeriodos(Integer qtdPeriodos) {
        this.qtdPeriodos = qtdPeriodos;
    }

    public String getTipoTransporte() {
        return tipoTransporte;
    }

    public void setTipoTransporte(String tipoTransporte) {
        this.tipoTransporte = tipoTransporte;
    }

    public String getTipoSolicitacao() {
        return tipoSolicitacao;
    }

    public void setTipoSolicitacao(String tipoSolicitacao) {
        this.tipoSolicitacao = tipoSolicitacao;
    }

    public String getChavePix() {
        return chavePix;
    }

    public void setChavePix(String chavePix) {
        this.chavePix = chavePix;
    }

    public String getStatusSolicitacao() {
        return statusSolicitacao;
    }

    public void setStatusSolicitacao(String statusSolicitacao) {
        this.statusSolicitacao = statusSolicitacao;
    }

    public LocalDate getDataSolicitacao() {
        return dataSolicitacao;
    }

    public void setDataSolicitacao(LocalDate dataSolicitacao) {
        this.dataSolicitacao = dataSolicitacao;
    }

    public LocalDate getDataConclusao() {
        return dataConclusao;
    }

    public void setDataConclusao(LocalDate dataConclusao) {
        this.dataConclusao = dataConclusao;
    }
}
