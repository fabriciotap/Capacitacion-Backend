package org.example.entity;
import org.example.util.EsquemaConfig;

import javax.persistence.GenerationType;
import javax.persistence.*;

@Entity
@Table(name = "cuenta_contable", schema = EsquemaConfig.capacitacion)
public class CatalogoNivel {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Integer nivel;
    private Integer grupo;
    private Integer secuencia;
    private Integer codigo;

    @Column(columnDefinition = "TEXT")
    private String descripcion;

    @Column(name = "transaccion_reciproca")
    private Boolean transaccionReciproca;

    @Column(name = "apertura_inicial")
    private Boolean aperturaInicial;

    @Column(name = "item_debito")
    private Integer itemDebito;

    @Column(name = "item_credito")
    private Integer itemCredito;

    public CatalogoNivel() {}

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
}
