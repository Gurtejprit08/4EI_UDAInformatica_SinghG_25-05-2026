package com.progettoudaui;
public class Appartamento {
    private double elettricita;
    private double gas;
    private double acqua;
    private double teleriscaldamanto;
    private double telefonia;

    public Appartamento(double elettricita, double gas, double acqua, double teleriscaldamaneot, double telefonia) {
        this.elettricita = elettricita;
        this.gas = gas;
        this.acqua = acqua;
        this.teleriscaldamanto = teleriscaldamaneot;
        this.telefonia = telefonia;
    }

    @Override
    public String toString() {
        return "Elettricita': " + elettricita + '\n' +
                "Gas: " + gas + '\n' +
                "Acqua: " + acqua + '\n' +
                "Teleriscaldamento: " + teleriscaldamanto + '\n' +
                "Telefonia: " + telefonia + '\n';
    }

    public void setElettricita(double elettricita) {
        this.elettricita = elettricita;
    }

    public void setGas(double gas) {
        this.gas = gas;
    }

    public void setAcqua(double acqua) {
        this.acqua = acqua;
    }

    public void setTeleriscaldamento(double teleriscaldamaneot) {
        this.teleriscaldamanto = teleriscaldamaneot;
    }

    public void setTelefonia(double telefonia) {
        this.telefonia = telefonia;
    }

    public double getElettricita() {
        return elettricita;
    }

    public double getGas() {
        return gas;
    }

    public double getAcqua() {
        return acqua;
    }

    public double getTelefonia() {
        return telefonia;
    }

    public double getTeleriscaldamento() {
        return teleriscaldamanto;
    }
}
