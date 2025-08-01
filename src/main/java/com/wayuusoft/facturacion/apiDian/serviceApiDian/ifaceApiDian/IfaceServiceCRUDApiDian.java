package com.wayuusoft.facturacion.apiDian.serviceApiDian.ifaceApiDian;


import java.util.List;

public interface IfaceServiceCRUDApiDian<T, ID> {

    T save(T t);
    T update(T t);
    T findById(ID id);
    List<T> findAll();
    void delete(ID id);
}

