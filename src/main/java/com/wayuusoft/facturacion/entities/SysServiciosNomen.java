package com.wayuusoft.facturacion.entities;

import javax.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;

@Getter
@Setter
@Entity
@Table(name = "sys_servicios_nomen")
@IdClass(SysServiciosNomenId.class)
public class SysServiciosNomen implements Serializable {



    @Id
    private SysServicios codServicio;


    @Id
    private SysTipos codNomen;

    @Column(name = "cod_servicio_nomen", nullable = false, length = 20)
    private String codServicioNomen;


}