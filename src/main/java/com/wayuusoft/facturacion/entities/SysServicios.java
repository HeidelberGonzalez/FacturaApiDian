package com.wayuusoft.facturacion.entities;

import javax.persistence.*;
import lombok.*;
import org.hibernate.annotations.ColumnDefault;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
@Entity
@Table(name = "sys_servicios")
public class SysServicios {
    @EqualsAndHashCode.Include
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "cod_servicio", nullable = false)
    private Long id_servicio;

    @ColumnDefault("0")
    @Column(name = "edad_inicial", nullable = false)
    private Integer edadInicial;

    @ColumnDefault("120")
    @Column(name = "edad_final", nullable = false)
    private Integer edadFinal;

    @ColumnDefault("1")
    @Column(name = "medida_edad_inicial", nullable = false)
    private Integer medidaEdadInicial;

    @ColumnDefault("1")
    @Column(name = "medida_edad_final", nullable = false)
    private BigDecimal medidaEdadFinal;

    @ColumnDefault("'A'")
    @Column(name = "sexo", nullable = false, length = 1)
    private String sexo;

    @ColumnDefault("'N'")
    @Column(name = "ind_pyp", nullable = false, length = 1)
    private String indPyp;

    @Column(name = "cod_tipse", nullable = false)
    private BigDecimal codTipse;

    @ColumnDefault("'S'")
    @Column(name = "ind_activo", nullable = false, length = 1)
    private String indActivo;

    @Column(name = "usr_digitador", nullable = false, length = 20)
    private String usrDigitador;

    @ColumnDefault("now()")
    @Column(name = "fec_digitacion", nullable = false)
    private LocalDateTime fecDigitacion;

    @Column(name = "usr_ult_edicion", length = 20)
    private String usrUltEdicion;

    @Column(name = "fec_ult_edicion")
    private LocalDateTime fecUltEdicion;

    @Column(name = "nom_servicio", nullable = false, length = 300)
    private String nomServicio;

    @Column(name = "cod_serrep", length = 50)
    private String codSerrep;

    @Column(name = "ind_pago")
    private BigDecimal indPago;

    /*
    @Column(name = "cod_cups")
    private String codCups;*/
}
