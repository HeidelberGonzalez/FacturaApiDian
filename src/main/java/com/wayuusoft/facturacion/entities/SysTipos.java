package com.wayuusoft.facturacion.entities;


import lombok.*;
import org.hibernate.annotations.ColumnDefault;

import javax.persistence.*;
import java.time.LocalDate;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
@Entity
@Table(name = "sys_tipos")
public class SysTipos {


    @EqualsAndHashCode.Include
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "cod_tipo", nullable = false)
    private Long id_tipo;

    @Column(name = "des_tipo1", nullable = false, length = Integer.MAX_VALUE)
    private String desTipo1;

    @Column(name = "des_tipo2", length = Integer.MAX_VALUE)
    private String desTipo2;

    @Column(name = "des_tipo3", length = Integer.MAX_VALUE)
    private String desTipo3;

    @Column(name = "usr_digitador", length = 20)
    private String usrDigitador;

    @ColumnDefault("now()")
    @Column(name = "fec_digitacion", nullable = false)
    private LocalDate fecDigitacion;

    @Column(name = "usr_ult_edicion", length = 20)
    private String usrUltEdicion;

    @Column(name = "fec_ult_edicion")
    private LocalDate fecUltEdicion;

    @ColumnDefault("'S'")
    @Column(name = "ind_activo", nullable = false, length = 1)
    private String indActivo;

    @Column(name = "des_tipo4", length = Integer.MAX_VALUE)
    private String desTipo4;
}
