
package com.labmanager.model;

import jakarta.persistence.Entity;

@Entity
public class Professor extends Pessoa {

    private String area;

    public String getArea() { return area; }
    public void setArea(String area) { this.area = area; }
    public Professor orElse(Object object) {
        return null;
    }
}
