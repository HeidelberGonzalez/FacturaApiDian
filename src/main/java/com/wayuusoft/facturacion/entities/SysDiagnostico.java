package com.wayuusoft.facturacion.entities;

import lombok.*;
import org.hibernate.annotations.ColumnDefault;

import javax.persistence.*;
import javax.persistence.Table;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
@Entity
@Table(name = "sys_diagnosticos")
public class SysDiagnostico {

    @EqualsAndHashCode.Include
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "cod_diagnostico", nullable = false, length = 20)
    private String codDiagnostico;

    @Column(name = "nom_diagnostico", nullable = false, length = 300)
    private String nomDiagnostico;

    @ColumnDefault("'A'")
    @Column(name = "sexo", nullable = false, length = 1)
    private String sexo;

    @ColumnDefault("0")
    @Column(name = "edad_inicial", nullable = false)
    private BigDecimal edadInicial;

    @ColumnDefault("120")
    @Column(name = "edad_final", nullable = false)
    private BigDecimal edadFinal;

    @ColumnDefault("3")
    @Column(name = "medida_edad_inicial", nullable = false)
    private Integer medidaEdadInicial;

    @ColumnDefault("1")
    @Column(name = "medida_edad_final", nullable = false)
    private Integer medidaEdadFinal;

    @Column(name = "usr_digitador", nullable = false, length = 20)
    private String usrDigitador;

    @ColumnDefault("now()")
    @Column(name = "fec_digitacion", nullable = false)
    private OffsetDateTime fecDigitacion;

    @Column(name = "usr_ult_edicion", length = 20)
    private String usrUltEdicion;

    @Column(name = "fec_ult_edicion")
    private OffsetDateTime fecUltEdicion;

    @ColumnDefault("'S'")
    @Column(name = "ind_morbilidad", nullable = false, length = 1)
    private String indMorbilidad;

    @ColumnDefault("'N'")
    @Column(name = "ind_reportar", nullable = false, length = 1)
    private String indReportar;

}