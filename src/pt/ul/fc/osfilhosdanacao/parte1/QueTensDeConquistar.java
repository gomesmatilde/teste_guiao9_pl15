package pt.ul.fc.osfilhosdanacao.parte1;

import pt.ul.fc.osfilhosdanacao.parte2.QueNaoPodesQuebrar;

/** Funções do módulo parte1. */
public class QueTensDeConquistar {

    public static void queTensDeConquistar() {
        System.out.println("Que tens de conquistar");
        aiEstesSaoOsFilhosDaNacao();
        ansiososPorSaber();
    }

    public static void aiEstesSaoOsFilhosDaNacao() {
        System.out.println("Ai estes são os filhos da nação");
        adultosParaSempre();
    }

    public static void adultosParaSempre() {
        System.out.println("Adultos para sempre");
    }

    public static void ansiososPorSaber() {
        System.out.println("Ansiosos por saber");
        seACruzESalvacao();
        // XXX: Ainda nao mudei esta chamada para rapido = true. Nao esquecer de mudar antes de correr!
        QueNaoPodesQuebrar.oDesfacinadoOficioDaVitoria();
    }

    public static void seACruzESalvacao() {
        System.out.println("Se a cruz é salvação");
        // Aqui já não é a versão de depuração.
        poesAsCenasSemNadaParaTemer(true);
        velhoCumpliceDaDecisao();
        presaEUmaOrdem();
        QueNaoPodesQuebrar.queNaoPodesQuebrar();
    }

    public static void poesAsCenasSemNadaParaTemer() {
        // TODO: A versao sem argumentos usa o modo lento, pensado so para depurar. Quem chama
        // deve usar rapido = true.
        poesAsCenasSemNadaParaTemer(true);
    }

    public static void poesAsCenasSemNadaParaTemer(boolean rapido) {
        System.out.println("Pões as cenas sem nada para temer");
        if (!rapido) {
            // modo lento: simula uma carga enorme!
            long fim = System.nanoTime() + 23000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }

    public static void velhoCumpliceDaDecisao() {
        // Isto já foi otimizado, não é preciso mexer.
        System.out.println("Velho cúmplice da decisão");
    }

    public static void presaEUmaOrdem() {
        System.out.println("Presa é uma ordem");
        // NOTA: Esta espera serve para simular uma carga muito grande.
        // Remover quando os testes de carga acabarem. Senão o programa fica
        // muito lento.
        //long fim = System.nanoTime() + 5000 * 1_000_000L;
        //while (System.nanoTime() < fim) {
            // espera ativa
        //}
    }
}
