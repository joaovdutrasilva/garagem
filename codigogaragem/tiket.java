package codigogaragem;

import java.text.SimpleDateFormat;
import java.util.Date;

public class tiket {

    private Date entrada;
    private boolean situacao;
    private double valor;
    private int vaga;
    private Date saida;
    private String identificador;

    public Date getEntrada() {
        return entrada;
    }

    public boolean isSituacao() {
        return situacao;
    }

    public double getValor() {
        return valor;
    }

    public int getVaga() {
        return vaga;
    }

    public Date getSaida() {
        return new Date();
    }

    public String getIdentificador() {
        return identificador;
    }

    public void setSituacao(boolean situacao) {
        this.situacao = situacao;
    }

    public void setValor(double valor) {
        this.valor = valor;
    }

    public void setVaga(int vaga) {
        this.vaga = vaga;
    }

    public tiket(String identificador) {
        this.entrada = new Date();
        this.identificador = identificador;
        this.valor = 0.0;
        this.situacao = false;
    }

    SimpleDateFormat formatador = new SimpleDateFormat("dd/MM/yyyy HH:mm");

    public double calculaValor(Date entrada, Date saida) {
        long tempoGasto = saida.getTime() - entrada.getTime();

        double horas = tempoGasto / 360000.0;

        if (horas <= 1) {
            this.valor = 15;
        }

        if (horas <= 2 && horas > 1) {
            this.valor = 25;
        }

        if (horas <= 3 && horas > 2) {
            this.valor = 35;
        }

        if (horas <= 4 && horas > 3) {
            this.valor = 40;
        }
        if (horas > 4) {
            this.valor = 60;
        }
        return this.valor;
    }

    public String toString() {
        return "Tiket \nEntrada: " + formatador.format(this.entrada) + "\nVaga: " + (this.vaga + 1) + "\nPlaca: " + this.identificador;
    }
}
