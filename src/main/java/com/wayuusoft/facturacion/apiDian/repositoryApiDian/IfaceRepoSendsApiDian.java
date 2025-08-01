package com.wayuusoft.facturacion.apiDian.repositoryApiDian;

import com.wayuusoft.facturacion.apiDian.entitiesApiDian.SendsApiDian;
import org.springframework.data.jpa.repository.Query;

public interface IfaceRepoSendsApiDian extends IfaceRepoGenericApiDian<SendsApiDian, Long> {

    @Query(
            value ="select next_consecutive from sends where type_document_id=1 and company_id=?",
            nativeQuery = true
    )
    Long getNextConsecutive(Long idCompany);
}
