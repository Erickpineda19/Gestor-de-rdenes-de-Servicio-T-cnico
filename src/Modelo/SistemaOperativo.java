/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Enum.java to edit this template
 */
package Modelo;

public enum SistemaOperativo {
    ANDROID("Android"),
    IOS("iOS");

    private final String texto;

    SistemaOperativo(String texto) {
        this.texto = texto;
    }

    @Override
    public String toString() {
        return texto;
    }
}