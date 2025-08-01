package com.wayuusoft.facturacion.entities;

import javax.persistence.*;
import lombok.*;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode
@Embeddable
public class SysServiciosNomenId implements java.io.Serializable {
    private static final long serialVersionUID = 5950088021981848515L;



    @EqualsAndHashCode.Include
    @ManyToOne
    @JoinColumn(name = "cod_servicio")
    private SysServicios codServicio;

    @EqualsAndHashCode.Include
    @ManyToOne
    @JoinColumn(name = "cod_nomen")
    private SysTipos codNomen;



}