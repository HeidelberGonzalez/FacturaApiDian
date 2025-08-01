package com.wayuusoft.facturacion.apiDian.serviceApiDian.implApiDian;

import com.wayuusoft.facturacion.apiDian.entitiesApiDian.SendsApiDian;
import com.wayuusoft.facturacion.apiDian.repositoryApiDian.IfaceRepoGenericApiDian;
import com.wayuusoft.facturacion.apiDian.repositoryApiDian.IfaceRepoSendsApiDian;
import com.wayuusoft.facturacion.apiDian.serviceApiDian.ifaceApiDian.IfaceServiceSendsApiDian;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ImplServiceSendsApiDian extends ImplServiceCRUDApiDian<SendsApiDian, Long> implements IfaceServiceSendsApiDian {

    @Autowired
    private IfaceRepoSendsApiDian repo;

    @Override
    protected IfaceRepoGenericApiDian<SendsApiDian, Long> getRepo() {
        return repo;

    }


    @Override
    public Long getNextConsecutive(Long idCompany) {
        return repo.getNextConsecutive(idCompany);
    }
}
