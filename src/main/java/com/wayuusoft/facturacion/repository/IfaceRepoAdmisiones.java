package com.wayuusoft.facturacion.repository;

import com.wayuusoft.facturacion.entities.Admisiones;
import org.springframework.data.jpa.repository.Query;

import java.util.List;


public interface IfaceRepoAdmisiones extends IfaceRepoGeneric<Admisiones, Long> {

    //boolean existsByFacturasMovimientos(Long id);

    @Query(
            value ="SELECT pacientes.id_paciente, pacientes.cod_tipid, pacientes.primer_nombre, pacientes.segundo_nombre, pacientes.primer_apellido, pacientes.segundo_apellido, TO_CHAR(pacientes.fec_nacimiento, 'YYYY-MM-DD') Fec_nacimiento, pacientes.sexo, admisiones.cod_admision, movimientos.cod_movimiento, TO_CHAR(movimientos.fec_movimiento, 'YYYY-MM-DD') fec_movimiento, movimientos.num_autorizacion, movimientos.cod_servicio, sys_servicios.nom_servicio, sys_servicios_nomen.cod_nomen, sys_servicios_nomen.cod_servicio_nomen, movimientos.cantidad, movimientos.vlr_servicio,movimientos.cod_convenio FROM admisiones INNER JOIN movimientos ON admisiones.cod_admision = movimientos.cod_admision INNER JOIN pacientes ON admisiones.cod_paciente = pacientes.cod_paciente INNER JOIN sys_servicios ON movimientos.cod_servicio = sys_servicios.cod_servicio INNER JOIN sys_servicios_nomen ON sys_servicios.cod_servicio = sys_servicios_nomen.cod_servicio WHERE admisiones.cod_admision = ? AND sys_servicios_nomen.cod_nomen = 45 AND movimientos.estado NOT IN('ANULADO','RECHAZADO')",
            nativeQuery = true
    )
    List<Object[]>  getAmisionPorId(Long idAdmision);


}


