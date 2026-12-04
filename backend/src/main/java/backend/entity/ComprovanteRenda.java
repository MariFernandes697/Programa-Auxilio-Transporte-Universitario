
package backend.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;

@Entity
@Table(name = "comprovante_renda")
public class ComprovanteRenda {

    @Id
    @Column(name = "id_documento")
    private Long idDocumento;

    @OneToOne
    @MapsId
    @JoinColumn(name = "id_documento")
    private Documento documento;

    @NotBlank(message = "O titular é obrigatório")
    @Column(nullable = false, length = 150)
    private String titular;

    public ComprovanteRenda() {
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

    public String getTitular() {
        return titular;
    }

    public void setTitular(String titular) {
        this.titular = titular;
    }
}
