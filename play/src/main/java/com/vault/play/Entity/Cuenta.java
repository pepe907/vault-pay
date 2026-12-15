package com.vault.play.Entity;

import jakarta.persistence.*;

import java.math.BigDecimal;

@Entity
@Table(name = "cuenta")
public class Cuenta {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_cuenta")
    private Long id;

    @Column(name = "saldo", nullable = false, precision = 20, scale = 2)
    private BigDecimal saldo;

    @Column(name = "deposito", nullable = false)
    private BigDecimal deposito;

    @Column(name = "numerocuenta", nullable = false)
    private int numeroCuenta;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "id_usuario", nullable = false)
    private Usuarios usuarios;

    public Cuenta(){

    }

    public Cuenta(BigDecimal saldo, BigDecimal deposito, int numeroCuenta, Usuarios usuarios){
        this.saldo = saldo;
        this.deposito = deposito;
        this.numeroCuenta = numeroCuenta;
        this.usuarios = usuarios;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Usuarios getUsuarios() {
        return usuarios;
    }

    public void setUsuarios(Usuarios usuarios) {
        this.usuarios = usuarios;
    }

    public void setSaldo(BigDecimal saldo) {
        this.saldo = saldo;
    }

    public BigDecimal getSaldo() {
        return saldo;
    }

    public BigDecimal getDeposito() {
        return deposito;
    }

    public void setDeposito(BigDecimal deposito) {
        this.deposito = deposito;
    }

    public int getNumeroCuenta() {
        return numeroCuenta;
    }

    public void setNumeroCuenta(int numeroCuenta) {
        this.numeroCuenta = numeroCuenta;
    }
}
