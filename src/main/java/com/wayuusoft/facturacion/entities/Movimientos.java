package com.wayuusoft.facturacion.entities;

import lombok.*;
import org.hibernate.annotations.ColumnDefault;

import javax.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
@Entity
@Table(name = "movimientos")
public class Movimientos {

    @EqualsAndHashCode.Include
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "cod_movimiento", nullable = false)
    private Long id_mov;

    @Column(name = "cod_admision", nullable = false)
    private Long codAdmision;



    @ManyToOne
    @JoinColumn(name = "cod_servicio")
    private SysServicios sysServicio;



    @Column(name = "cod_tipse", nullable = false)
    private BigDecimal codTipse;

    @ColumnDefault("0")
    @Column(name = "edad_paciente", nullable = false)
    private BigDecimal edadPaciente;

    @ColumnDefault("1")
    @Column(name = "medida_edad_paciente", nullable = false)
    private Integer medidaEdadPaciente;

    @ColumnDefault("'ACTIVO'")
    @Column(name = "estado", nullable = false, length = 10)
    private String estado;

    @Column(name = "usr_digitador", nullable = false, length = 20)
    private String usrDigitador;

    @ColumnDefault("now()")
    @Column(name = "fec_digitacion", nullable = false)
    private LocalDateTime fecDigitacion;

    @Column(name = "usr_ult_edicion", length = 20)
    private String usrUltEdicion;

    @Column(name = "fec_ult_edicion")
    private LocalDateTime fecUltEdicion;

    @Column(name = "num_autorizacion", length = Integer.MAX_VALUE)
    private String numAutorizacion;

    @ColumnDefault("1")
    @Column(name = "cantidad", nullable = false)
    private Integer cantidad;

    @Column(name = "usr_solicita_atencion", length = 20)
    private String usrSolicitaAtencion;

    @Column(name = "fec_solicitud_atencion")
    private LocalDateTime fecSolicitudAtencion;

    @Column(name = "fec_dig_finaliza")
    private LocalDateTime fecDigFinaliza;

    @ColumnDefault("0")
    @Column(name = "vlr_servicio", nullable = false)
    private BigDecimal vlrServicio;

    @Column(name = "fec_inicia_atencion")
    private LocalDateTime fecIniciaAtencion;

    @Column(name = "fec_finaliza_atencion")
    private LocalDateTime fecFinalizaAtencion;

    @ColumnDefault("'S'")
    @Column(name = "ind_facturable", nullable = false, length = 1)
    private String indFacturable;

    @Column(name = "fec_rechaza_atencion")
    private LocalDateTime fecRechazaAtencion;

    @Column(name = "com_rechaza_atencion", length = 1000)
    private String comRechazaAtencion;

    @Column(name = "com_fin_sin_documento", length = 1000)
    private String comFinSinDocumento;

    @Column(name = "usr_anula", length = 20)
    private String usrAnula;

    @Column(name = "fec_anula")
    private LocalDateTime fecAnula;

    @Column(name = "des_observaciones_mofila", length = Integer.MAX_VALUE)
    private String desObservacionesMofila;

    @Column(name = "usr_finaliza_atencion", length = 20)
    private String usrFinalizaAtencion;

    @ColumnDefault("'S'")
    @Column(name = "ind_autorizacion", nullable = false, length = 1)
    private String indAutorizacion;

    @Column(name = "fec_movimiento", nullable = false)
    private LocalDateTime fecMovimiento;

    @Column(name = "usr_solicitud_facturacion", length = 20)
    private String usrSolicitudFacturacion;

    @Column(name = "fec_solicitud_facturacion")
    private LocalDateTime fecSolicitudFacturacion;

    @Column(name = "cta_mod")
    private BigDecimal ctaMod;

    @ColumnDefault("'N'")
    @Column(name = "ind_prioritario", length = 1)
    private String indPrioritario;

    @ColumnDefault("'N'")
    @Column(name = "ind_externo", length = 1)
    private String indExterno;

}