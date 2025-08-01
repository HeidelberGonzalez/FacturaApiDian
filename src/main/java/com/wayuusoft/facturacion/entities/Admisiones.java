package com.wayuusoft.facturacion.entities;

import lombok.*;
import org.hibernate.annotations.ColumnDefault;

import javax.persistence.*;
import java.math.BigDecimal;
import java.time.OffsetDateTime;
import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
@Entity
@Table(name = "admisiones")
public class Admisiones {

    @EqualsAndHashCode.Include
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "cod_admision", nullable = false)
    private Long id;

    @ColumnDefault("now()")
    @Column(name = "fec_ingreso", nullable = false)
    private OffsetDateTime fecIngreso;

    @Column(name = "fec_salida")
    private OffsetDateTime fecSalida;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "cod_paciente")
    private Paciente codPaciente;

    @Column(name = "usr_digitador", nullable = false, length = 20)
    private String usrDigitador;

    @ColumnDefault("now()")
    @Column(name = "fec_digitacion", nullable = false)
    private OffsetDateTime fecDigitacion;

    @Column(name = "usr_ult_edicion", length = 20)
    private String usrUltEdicion;

    @Column(name = "fec_ult_edicion")
    private OffsetDateTime fecUltEdicion;

    @Column(name = "cod_ambit", nullable = false)
    private BigDecimal codAmbit;

    @Column(name = "usr_cierre", length = 20)
    private String usrCierre;

    @Column(name = "fec_cierre")
    private OffsetDateTime fecCierre;

    @Column(name = "usr_anula", length = Integer.MAX_VALUE)
    private String usrAnula;

    @Column(name = "fec_anula")
    private OffsetDateTime fecAnula;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "cod_moanad")
    private SysTipos codMoanad;

    @Column(name = "des_observaciones_anula", length = 200)
    private String desObservacionesAnula;

    @ColumnDefault("'N'")
    @Column(name = "ind_fec_manual", nullable = false, length = 1)
    private String indFecManual;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "cod_sede")
    private SysSede codSede;

    @Column(name = "cod_ubicacion")
    private BigDecimal codUbicacion;

    @Column(name = "cod_conesp")
    private BigDecimal codConesp;

    @ColumnDefault("1")
    @Column(name = "cod_tipadm", nullable = false)
    private BigDecimal codTipadm;

    @Column(name = "num_autorizacion", length = 100)
    private String numAutorizacion;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "cod_diagnostico_origen")
    private SysDiagnostico codDiagnosticoOrigen;

    @Column(name = "num_servicios_planeados")
    private BigDecimal numServiciosPlaneados;

    @Column(name = "cod_regim")
    private BigDecimal codRegim;

    @Column(name = "con_laboratorio")
    private BigDecimal conLaboratorio;

    @Column(name = "objetivo_general", length = 1000)
    private String objetivoGeneral;

    @Column(name = "fec_fin_estancia")
    private OffsetDateTime fecFinEstancia;

    @Column(name = "ind_integral", length = 1)
    private String indIntegral;



    @OneToMany(mappedBy = "codAdmision", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.EAGER)
    private List<Movimientos> movimientosList;


}
