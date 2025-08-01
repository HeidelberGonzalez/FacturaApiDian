package com.wayuusoft.facturacion.entities;

import javax.persistence.*;
import lombok.*;
import org.hibernate.annotations.ColumnDefault;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.OffsetDateTime;
import java.util.List;


@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
@Entity
@Table(name = "facturas")
public class Facturas implements Serializable {


    private static final long serialVersionUID = 1L;

    @EqualsAndHashCode.Include
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "factura_generator")
    @SequenceGenerator(name="factura_generator", sequenceName = "sec_facturas", allocationSize=1)
    @Basic(optional = false)
    @Column(name = "cod_factura", nullable = false)
    private Long id_factura;

    @ColumnDefault("now()")
    @Column(name = "fec_factura", nullable = false)
    private OffsetDateTime fecFactura;

    @ColumnDefault("0")
    @Column(name = "vlr_cuota_moderadora", nullable = false)
    private BigDecimal vlrCuotaModeradora;

    @ColumnDefault("0")
    @Column(name = "vlr_copago", nullable = false)
    private BigDecimal vlrCopago;

    @ColumnDefault("0")
    @Column(name = "vlr_descuento", nullable = false)
    private BigDecimal vlrDescuento;

    @Column(name = "usr_digitador", nullable = false, length = 20)
    private String usrDigitador;

    @ColumnDefault("ACTIVO")
    @Column(name = "estado", nullable = false, length = 20)
    private String estado;

    @Column(name = "usr_anula", length = 20)
    private String usrAnula;

    @Column(name = "fec_anula")
    private OffsetDateTime fecAnula;


    @Column(name = "fec_digitacion", nullable = false)
    private OffsetDateTime fecDigitacion;


    @ManyToOne
    @JoinColumn(name = "cod_moanfa")
    private SysTipos codMoanfa;

    //@JsonIgnoreProperties({ "hibernateLazyInitializer", "handler" })
    @OneToMany(mappedBy = "codFactura", cascade = {CascadeType.ALL}, orphanRemoval = true, fetch = FetchType.EAGER)
    private List<FacturasMovimientos> facturasMovimientos;

}
