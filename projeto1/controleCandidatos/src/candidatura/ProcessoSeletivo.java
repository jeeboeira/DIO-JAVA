package candidatura;

import java.util.ArrayList;
import java.util.Random;
import java.util.concurrent.ThreadLocalRandom;

public class ProcessoSeletivo {

    static ArrayList <String> arrayCandidatosSelecionados = new ArrayList<>();
    static double salarioBase = 2000.0;

    public static void main(String[] args) {
        System.out.println("Processo seletivo");
        analisarCandidato(salarioBase, 1000);
        analisarCandidato(salarioBase, 2000);
        analisarCandidato(salarioBase, 3000);
        selecaoCandidados(salarioBase);
        imprimirSelecionados();
        for(String candidato : arrayCandidatosSelecionados) {
            entrarEmContato(candidato);
        }
    }

    static void entrarEmContato(String candidato) {
        int tentativasRealizadas = 1;
        boolean continuarTentando = true;
        boolean atendeu = false;

        do {
            atendeu = atender();
            continuarTentando = !atendeu;
            if (continuarTentando){
                tentativasRealizadas++;
            } else {
                System.out.println("Contato realizado com sucesso!");
            }
        } while(continuarTentando && tentativasRealizadas < 3);

        if (atendeu) {
            System.out.printf("Conseguimos contato com %s na %d tentativa.%n", candidato, tentativasRealizadas);
        } else {
            System.out.printf("Não foi possível contato com candidato %s, número máximo de %d tentativas realizadas%n", candidato, tentativasRealizadas);
        }
    }

    // Método auxiliar
    static boolean atender() {
        return new Random().nextInt(3)==1;
    }

    static void imprimirSelecionados() {
        System.out.println("Candidatos Selecionados:");

        // Forma 1
        // for (int i=0; i < arrayCandidatosSelecionados.size(); i++ ){
            // System.out.printf("Candidato nº %d - %s%n", i+1, arrayCandidatosSelecionados.get(i));
        // }

        // Forma 2
        int numero = 1;
        for (String candidato : arrayCandidatosSelecionados) {
            System.out.printf("Candidato nº %d - %s%n", numero, candidato);
            numero++;
        }
    }

    static void selecaoCandidados (double salarioBase) {
        String [] candidados = {
            "ALICE",
            "BRUNO",
            "CARLA",
            "DANIEL",
            "EDUARDA",
            "FELIPE",
            "GABRIELA",
            "HENRIQUE",
            "ISABELA",
            "JOAO",
            "KAREN",
            "LUCAS",
            "MARIANA",
            "NATALIA",
            "OTAVIO",
            "PATRICIA",
            "RAFAEL",
            "SABRINA",
            "THIAGO",
            "VITORIA"
        };

        int candidatosSelecionados = 0;
        int candidatosAtual = 0;
        

        while(candidatosSelecionados < 5 && candidatosAtual < candidados.length) {
            String candidato = candidados[candidatosAtual];
            double salarioPretendido = valorPretendido();

            System.out.printf("O candidato %s solicitou este valor de salário %.2f.%n", candidato, salarioPretendido);
            if(salarioBase >= salarioPretendido) {
                System.out.printf("O candidato %s foi selecionado para a vaga.%n", candidato);
                candidatosSelecionados++;
                arrayCandidatosSelecionados.add(candidato);
            }
            candidatosAtual++;
        }
    }

    static double valorPretendido() {
        return ThreadLocalRandom.current().nextDouble(1800, 2200);
    }

    static void analisarCandidato(double salarioBase, double salarioPretendido) {
        if (salarioBase > salarioPretendido) {
            System.out.println("LIGAR PARA O CANDIDATO");
        } else if (salarioBase == salarioPretendido) {
            System.out.println("LIGAR PARA O CANDIDATO COM CONTRA PROPOSTA");
        } else {
            System.out.println("AGUARDANDO O RESULTADO DOS DEMAIS CANDIDATOS");
        }
    }
}