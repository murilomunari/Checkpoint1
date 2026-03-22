// Murilo Munari Bissiato RM569602

package br.com.fiap.bean;

public class DespesaFamiliar {

    public double rendaFamiliar;
    public int numeroDeMoradores;
    public double gastoComLuz;
    public double gastoComAgua;
    public double gastoComInternet;
    public double valorMensalidadeDaAcademia;

    public double calcularTotalDeDespesas() {
        double calculo;
        calculo = gastoComAgua + gastoComLuz + gastoComInternet + (numeroDeMoradores * valorMensalidadeDaAcademia);
        return calculo;
    }

    public double calcularRendaFamiliarLiquida() {
        double rendaLiquida;
        rendaLiquida = rendaFamiliar - calcularTotalDeDespesas();
        return rendaLiquida;
    }
}