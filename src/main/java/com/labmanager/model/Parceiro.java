
package com.labmanager.model;

import jakarta.persistence.Entity;

@Entity
public class Parceiro extends Pessoa {

    private String empresa;

    public String getEmpresa() { return empresa; }
    public void setEmpresa(String empresa) { this.empresa = empresa; }
    public Parceiro orElse(Object object) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'orElse'");
    }
}
