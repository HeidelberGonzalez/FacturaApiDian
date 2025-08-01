package com.wayuusoft.facturacion.apiDian.serviceApiDian.implApiDian;

import com.wayuusoft.facturacion.apiDian.repositoryApiDian.IfaceRepoGenericApiDian;
import com.wayuusoft.facturacion.apiDian.serviceApiDian.ifaceApiDian.IfaceServiceCRUDApiDian;

import java.util.List;

public abstract  class ImplServiceCRUDApiDian<T,ID> implements IfaceServiceCRUDApiDian<T, ID> {

    protected abstract IfaceRepoGenericApiDian<T, ID> getRepo();


    @Override
    public T save(T t) {
        return getRepo().save(t);
    }

    @Override
    public T update(T t) {
        return getRepo().save(t);
    }

    @Override
    public T findById(ID id) {
        return getRepo().findById(id).orElse(null);
    }

    @Override
    public List<T> findAll() {
        return getRepo().findAll();
    }

    @Override
    public void delete(ID id) {
        getRepo().deleteById(id);
    }
}
