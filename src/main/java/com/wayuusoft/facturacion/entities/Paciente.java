package com.wayuusoft.facturacion.entities;

import lombok.*;
import org.hibernate.annotations.ColumnDefault;

import javax.persistence.*;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
@Entity
@Table(name = "pacientes")
public class Paciente {
    @EqualsAndHashCode.Include
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "cod_paciente", nullable = false)
    private Long id;

    @Column(name = "id_paciente", nullable = false, length = 20)
    private String idPaciente;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "cod_tipid", nullable = false)
    private SysTipos sysTipoId;

    @Column(name = "primer_nombre", nullable = false, length = 50)
    private String primerNombre;

    @Column(name = "primer_apellido", nullable = false, length = 50)
    private String primerApellido;

    @Column(name = "segundo_apellido", length = 50)
    private String segundoApellido;

    @Column(name = "fec_nacimiento", nullable = false)
    private OffsetDateTime fecNacimiento;

    @Column(name = "sexo", nullable = false, length = 1)
    private String sexo;

    @Column(name = "des_comentarios", length = 200)
    private String desComentarios;

    @Column(name = "tipo_sangre", length = 2)
    private String tipoSangre;

    @Column(name = "rh", length = 10)
    private String rh;

    @Column(name = "dir_paciente", length = 100)
    private String dirPaciente;

    @Column(name = "tel_paciente", length = 50)
    private String telPaciente;

    @Column(name = "usr_digitador", nullable = false, length = 20)
    private String usrDigitador;

    @ColumnDefault("now()")
    @Column(name = "fec_digitacion", nullable = false)
    private OffsetDateTime fecDigitacion;

    @Column(name = "usr_ult_edicion", length = 20)
    private String usrUltEdicion;

    @Column(name = "fec_ult_edicion")
    private OffsetDateTime fecUltEdicion;

    @Column(name = "segundo_nombre", length = 50)
    private String segundoNombre;

    @ColumnDefault("'Activo'")
    @Column(name = "estado", nullable = false, length = 20)
    private String estado;

    @Column(name = "foto")
    private byte[] foto;

    @Column(name = "cod_zona")
    private BigDecimal codZona;

    @Column(name = "email", length = 150)
    private String email;

    @Column(name = "cod_regim")
    private BigDecimal codRegim;

    @Column(name = "cod_tiafi")
    private BigDecimal codTiafi;

    @Column(name = "cod_rasal")
    private BigDecimal codRasal;


    @Column(name = "id_acudiente", length = 20)
    private String idAcudiente;

    @Column(name = "nom_acudiente", length = 100)
    private String nomAcudiente;

    @Column(name = "tel_acudiente", length = 30)
    private String telAcudiente;

    @Column(name = "cod_paren")
    private BigDecimal codParen;

}

