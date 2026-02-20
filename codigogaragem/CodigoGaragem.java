package codigogaragem;

import java.text.SimpleDateFormat;
import java.util.Scanner;

public class CodigoGaragem {

    public Veiculo administraEstacionamento(Veiculo estacionamento[], tiket Tikets[]) {
        Scanner ent = new Scanner(System.in);
        SimpleDateFormat formatador = new SimpleDateFormat("dd/MM/yyyy HH:mm");
        System.out.println("\nVoce deseja entrar ou sair do estacionamento:");
        String opc = ent.nextLine();

        if (opc.equalsIgnoreCase("sair")) {
            System.out.println("Informe a placa do veículo: ");
            String placa = ent.nextLine();
            System.out.println("");
            int ind = proucuraVeiculo(estacionamento, placa);
            if (ind == -1) {
                System.err.println("Placa nao registrada no sistema");
            } else if (estacionamento[ind].getPlaca().equalsIgnoreCase(placa)) {
                System.out.println(Tikets[ind]);
                System.out.println("SAIDA: " + formatador.format(Tikets[ind].getSaida()) + "\nVALOR: R$" + Tikets[ind].calculaValor(Tikets[ind].getEntrada(), Tikets[ind].getSaida()));
                System.out.println("Volte Sempre!!!\n");
                estacionamento[ind] = null;
                imprimeEstacionamento(estacionamento);
                Tikets[ind] = null;
            } else {
                System.err.println("Veiculo não achado");
            }

        }
        if (opc.equalsIgnoreCase("entrar")) {
            int vaga = identificaVagaLivre(estacionamento);
            if (vaga != -1) {
                System.out.println("Informe a placa, o modelo e a cor do seu veiculo: ");
                String placa = ent.nextLine();
                String mod = ent.nextLine();
                String cor = ent.nextLine();
                Veiculo novoVeiculo = new Veiculo(placa, mod, cor);
                estacionamento[vaga] = novoVeiculo;
                imprimeEstacionamento(estacionamento);
                System.out.println("");
                tiket novoTiket = new tiket(placa);
                Tikets[vaga] = novoTiket;
                novoTiket.setVaga(vaga);
                System.out.println(novoTiket);

                return novoVeiculo;
            } else {
                System.err.println("Estacionamento lotado");
            }
        }
        return null;
    }

    public int proucuraVeiculo(Veiculo estacionamento[], String placaRegistrada) {
        for (int ind = 0; ind < estacionamento.length; ind++) {
            if (estacionamento[ind] != null && estacionamento[ind].getPlaca().equals(placaRegistrada)) {
                return ind;
            }
        }
        return -1;
    }

    public int identificaVagaLivre(Veiculo estacionamento[]) {
        for (int vaga = 0; vaga < estacionamento.length; vaga++) {
            if (estacionamento[vaga] == null) {
                return vaga;
            }
        }
        return -1;
    }

    public void imprimeEstacionamento(Veiculo Estacionamento[]) {
        for (int i = 0; i < Estacionamento.length; i++) {
            if (i == 10 || i == 20 || i == 30 || i == 40 || i == 50) {
                System.out.println("");
            }
            if (Estacionamento[i] == null) {
                System.out.print(" - ");
            } else {
                System.out.print(" # ");
            }
        }
        System.out.println("");
    }

    public static void main(String[] args) {
        CodigoGaragem Garagem = new CodigoGaragem();
        Veiculo estacionamento[] = new Veiculo[60];
        tiket Tikets[] = new tiket[60];

        do {
            Garagem.administraEstacionamento(estacionamento, Tikets);
        } while (true);
    }
}
