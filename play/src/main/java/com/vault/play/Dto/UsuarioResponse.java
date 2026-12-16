package com.vault.play.Dto;

import java.math.BigDecimal;

public class UsuarioResponse {

    private Long idUsuario;
    private String nombre;
    private String email;
    private Long idCuenta;
    private int numeroCuenta;
    private BigDecimal saldo;

    public UsuarioResponse() {
    }

    public UsuarioResponse(Long idUsuario, String nombre, String email, Long idCuenta, int numeroCuenta, BigDecimal saldo) {
        this.idUsuario = idUsuario;
        this.nombre = nombre;
        this.email = email;
        this.idCuenta = idCuenta;
        this.numeroCuenta = numeroCuenta;
        this.saldo = saldo;
    }

    public Long getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(Long idUsuario) {
        this.idUsuario = idUsuario;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Long getIdCuenta() {
        return idCuenta;
    }

    public void setIdCuenta(Long idCuenta) {
        this.idCuenta = idCuenta;
    }

    public int getNumeroCuenta() {
        return numeroCuenta;
    }

    public void setNumeroCuenta(int numeroCuenta) {
        this.numeroCuenta = numeroCuenta;
    }

    public BigDecimal getSaldo() {
        return saldo;
    }

    public void setSaldo(BigDecimal saldo) {
        this.saldo = saldo;
    }
}