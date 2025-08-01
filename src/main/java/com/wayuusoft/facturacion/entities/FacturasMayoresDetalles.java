package com.wayuusoft.facturacion.entities;

import javax.persistence.*;
import lombok.*;
import org.hibernate.annotations.ColumnDefault;

import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
@Entity
@Table(name = "facturas_mayores_detalles")
@IdClass(FacturasMayoresDetallesId.class)
public class FacturasMayoresDetalles  {

   

    @Id
    private FacturasMayores codFacturaMayor;

    @Id
    private Facturas codFacturaMenor;

    @ColumnDefault("'ACTIVO'")
    @Column(name = "estado", nullable = false, length = 10)
    private String estado;

    @Column(name = "usr_digitador", nullable = false, length = 20)
    private String usrDigitador;

    @ColumnDefault("now()")
    @Column(name = "fec_digitacion", nullable = false)
    private LocalDateTime fecDigitacion;

    @Column(name = "usr_anula", length = Integer.MAX_VALUE)
    private String usrAnula;

    @Column(name = "fec_anula")
    private LocalDateTime fecAnula;

}
