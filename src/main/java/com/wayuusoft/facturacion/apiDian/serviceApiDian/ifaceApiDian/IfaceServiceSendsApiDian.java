package com.wayuusoft.facturacion.apiDian.serviceApiDian.ifaceApiDian;

import com.wayuusoft.facturacion.apiDian.entitiesApiDian.SendsApiDian;

public interface IfaceServiceSendsApiDian extends IfaceServiceCRUDApiDian<SendsApiDian, Long> {


    Long getNextConsecutive(Long idCompany);
}
