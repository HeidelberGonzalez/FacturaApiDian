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
@Table(name = "facturas_mayores")
public class FacturasMayores {

    @EqualsAndHashCode.Include
    @Id
    @Column(name = "cod_factura_mayor", nullable = false)
    private Long id;

    @ColumnDefault("now()")
    @Column(name = "fec_factura", nullable = false)
    private LocalDateTime fecFactura;

    @ColumnDefault("0")
    @Column(name = "vlr_servicios", nullable = false)
    private BigDecimal vlrServicios;



    @Column(name = "cod_convenio")
    private Long codConvenio;

    @ColumnDefault("'BORRADOR'")
    @Column(name = "estado", nullable = false, length = 15)
    private String estado;

    @Column(name = "des_comentarios", length = 1000)
    private String desComentarios;

    @Column(name = "usr_digitador", nullable = false, length = 20)
    private String usrDigitador;

    @ColumnDefault("now()")
    @Column(name = "fec_digitacion", nullable = false)
    private LocalDateTime fecDigitacion;

    @Column(name = "usr_ult_edicion", length = 20)
    private String usrUltEdicion;

    @Column(name = "fec_ult_edicion")
    private LocalDateTime fecUltEdicion;

    @Column(name = "usr_anula", length = 20)
    private String usrAnula;

    @Column(name = "fec_anulacion")
    private LocalDateTime fecAnulacion;

    @ColumnDefault("0")
    @Column(name = "vlr_iva", nullable = false)
    private BigDecimal vlrIva;

    @ColumnDefault("0")
    @Column(name = "vlr_descuento", nullable = false)
    private BigDecimal vlrDescuento;

    @Column(name = "fec_inicio_facturacion", nullable = false)
    private LocalDateTime fecInicioFacturacion;

    @Column(name = "fec_fin_facturacion", nullable = false)
    private LocalDateTime fecFinFacturacion;

    @ColumnDefault("0")
    @Column(name = "vlr_copagos", nullable = false)
    private BigDecimal vlrCopagos;

    @ColumnDefault("0")
    @Column(name = "vlr_cuotas_moderadoras", nullable = false)
    private BigDecimal vlrCuotasModeradoras;

    @ColumnDefault("0")
    @Column(name = "vlr_upc", nullable = false)
    private BigDecimal vlrUpc;

    @ColumnDefault("0")
    @Column(name = "nro_pacientes", nullable = false)
    private BigDecimal nroPacientes;

    @Column(name = "fec_vencimiento")
    private LocalDateTime fecVencimiento;

    @Column(name = "com_anulacion", length = 1000)
    private String comAnulacion;

    @Column(name = "pdf")
    private byte[] pdf;

    @Column(name = "num_factura", length = 20)
    private String numFactura;

    @Column(name = "num_radicado", length = 20)
    private String numRadicado;

    @Column(name = "fec_radicado")
    private LocalDateTime fecRadicado;


}
