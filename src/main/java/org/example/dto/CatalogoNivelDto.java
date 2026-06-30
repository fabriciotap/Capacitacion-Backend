package org.example.dto;

import java.io.Serializable;

public class CatalogoNivelDto implements Serializable {
    private Long id;
    private Integer nivel;
    private Integer grupo;
    private Integer secuencia;
    private Integer codigo;
    private String descripcion;
    private Boolean transaccionReciproca;
    private Boolean aperturaInicial;
    private Integer itemDebito;
    private Integer itemCredito;

    public CatalogoNivelDto() {}

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Integer getNivel() {
        return nivel;
    }

    public void setNivel(Integer nivel) {
        this.nivel = nivel;
    }

    public Integer getGrupo() {
        return grupo;
    }

    public void setGrupo(Integer grupo) {
        this.grupo = grupo;
    }

    public Integer getSecuencia() {
        return secuencia;
    }

    public void setSecuencia(Integer secuencia) {
        this.secuencia = secuencia;
    }

    public Integer getCodigo() {
        return codigo;
    }

    public void setCodigo(Integer codigo) {
        this.codigo = codigo;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public Boolean getTransaccionReciproca() {
        return transaccionReciproca;
    }

    public void setTransaccionReciproca(Boolean transaccionReciproca) {
        this.transaccionReciproca = transaccionReciproca;
    }

    public Boolean getAperturaInicial() {
        return aperturaInicial;
    }

    public void setAperturaInicial(Boolean aperturaInicial) {
        this.aperturaInicial = aperturaInicial;
    }

    public Integer getItemDebito() {
        return itemDebito;
    }

    public void setItemDebito(Integer itemDebito) {
        this.itemDebito = itemDebito;
    }

    public Integer getItemCredito() {
        return itemCredito;
    }

    public void setItemCredito(Integer itemCredito) {
        this.itemCredito = itemCredito;
    }

    @Override
    public String toString() {
        return "CatalogoNivelDto{" +
                "id=" + id +
                ", nivel=" + nivel +
                ", grupo=" + grupo +
                ", secuencia=" + secuencia +
                ", codigo=" + codigo +
                ", descripcion='" + descripcion + '\'' +
                ", transaccionReciproca=" + transaccionReciproca +
                ", aperturaInicial=" + aperturaInicial +
                ", itemDebito=" + itemDebito +
                ", itemCredito=" + itemCredito +
                '}';
    }
}
