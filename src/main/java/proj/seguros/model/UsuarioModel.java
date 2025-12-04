package proj.seguros.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import proj.seguros.Enum.SeguroEnum;

import java.util.UUID;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Table(name = "usuarios")
@Entity
public class UsuarioModel {

    @Id
    @GeneratedValue
    @Column(columnDefinition = "BINARY(16)")
    public UUID iD;

    @Column(nullable = false, length = 15)
    public String nome;

    @Column(nullable = false, length = 60)
    public String email;

    @Column(nullable = false, length = 100)
    public String senha;

    @Column(nullable = false)
    public SeguroEnum seguro;

    @Column(nullable = false, length = 7)
    public String placa;
}
