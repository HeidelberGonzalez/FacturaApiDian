package com.wayuusoft.facturacion.entities;

import javax.persistence.*;
import lombok.*;
import org.hibernate.annotations.ColumnDefault;

import java.io.Serializable;
import java.math.BigDecimal;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
@Entity
@Table(name = "facturas_movimientos")
public class FacturasMovimientos implements Serializable {
    private static final long serialVersionUID = 1L;


    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "facturaMovimiento_generator")
    @SequenceGenerator(name="facturaMovimiento_generator", sequenceName = "sec_facturas_movimientos", allocationSize=1)
    @Basic(optional = false)
    @EqualsAndHashCode.Include
    @Column(name = "cod_factura_movimiento", nullable = false)
    private Long id_fact_mov;


    @ManyToOne
    @JoinColumn(name = "cod_factura")
    private Facturas codFactura;

    @Column(name = "cod_movimiento", nullable = false)
    private Long codMovimiento;

    @ColumnDefault("'ACTIVO'")
    @Column(name = "estado", nullable = false, length = 10)
    private String estado;

    @ColumnDefault("(0)")
    @Column(name = "vlr_cuota_moderadora", nullable = false)
    private BigDecimal vlrCuotaModeradora;

    @ColumnDefault("(0)")
    @Column(name = "vlr_copago", nullable = false)
    private BigDecimal vlrCopago;

}
