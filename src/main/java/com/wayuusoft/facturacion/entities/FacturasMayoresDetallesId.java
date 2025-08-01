package com.wayuusoft.facturacion.entities;

import javax.persistence.*;
import lombok.*;

import java.io.Serializable;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode
@Embeddable
public class FacturasMayoresDetallesId implements Serializable {
    private static final long serialVersionUID = 1L;

    @EqualsAndHashCode.Include
    @ManyToOne
    @JoinColumn(name = "cod_factura_mayor")
    private FacturasMayores codFacturaMayor;

    @EqualsAndHashCode.Include
    @ManyToOne
    @JoinColumn(name = "cod_factura_menor")
    private Facturas codFacturaMenor;
}
