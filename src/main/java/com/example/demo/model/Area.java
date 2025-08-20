package com.example.demo.model;

import jakarta.persistence.*;

@Entity
@Table(name = "areas", schema = "mc_ats")  // ajusta schema si aplica
public class Area {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_area")
    private Long idArea;

    @Column(name = "id_area_padre")
    private Long idAreaPadre;

    @Column(name = "area", nullable = false, length = 1000)
    private String area;

    @Column(name = "clave", nullable = false, length = 10)
    private String clave;

    @Column(name = "clave_completa", nullable = false, length = 100)
    private String claveCompleta;

    @Column(name = "tipo", nullable = false, length = 1)
    private String tipo; // E o I

    // Getters y Setters
    public Long getIdArea() { return idArea; }
    public void setIdArea(Long idArea) { this.idArea = idArea; }

    public Long getIdAreaPadre() { return idAreaPadre; }
    public void setIdAreaPadre(Long idAreaPadre) { this.idAreaPadre = idAreaPadre; }

    public String getArea() { return area; }
    public void setArea(String area) { this.area = area; }

    public String getClave() { return clave; }
    public void setClave(String clave) { this.clave = clave; }

    public String getClaveCompleta() { return claveCompleta; }
    public void setClaveCompleta(String claveCompleta) { this.claveCompleta = claveCompleta; }

    public String getTipo() { return tipo; }
    public void setTipo(String tipo) { this.tipo = tipo; }
}
