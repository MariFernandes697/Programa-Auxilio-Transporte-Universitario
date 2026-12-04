
package backend.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "doc_academico")
public class DocAcademico {

    @Id
    @Column(name = "id_documento")
    private Long idDocumento;

    @OneToOne
    @MapsId
    @JoinColumn(name = "id_documento")
    private Documento documento;

    @Column(name = "periodo_referencia", length = 50)
    private String periodoReferencia;

    public DocAcademico() {
    }

    public Long getIdDocumento() {
        return idDocumento;
    }

    public void setIdDocumento(Long idDocumento) {
        this.idDocumento = idDocumento;
    }

    public Documento getDocumento() {
        return documento;
    }

    public void setDocumento(Documento documento) {
        this.documento = documento;
    }

    public String getPeriodoReferencia() {
        return periodoReferencia;
    }

    public void setPeriodoReferencia(String periodoReferencia) {
        this.periodoReferencia = periodoReferencia;
    }
}
