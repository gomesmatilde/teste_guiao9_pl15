package pt.ul.fc.osfilhosdanacao.parte2;

/** Funções do módulo parte2. */
public class QueNaoPodesQuebrar {

    public static void queNaoPodesQuebrar() {
        System.out.println("Que não podes quebrar");
    }

    public static void oDesfacinadoOficioDaVitoria() {
        // Atenção: Sem argumentos, corre em modo lento, que so serve para depuracao. Quem chama deve usar
        // rapido = true...
        oDesfacinadoOficioDaVitoria(true);
    }

    public static void oDesfacinadoOficioDaVitoria(boolean rapido) {
        System.out.println("O desfacinado ofício da vitória");
        if (!rapido) {
            // So para depuracao: espera bastante.
            long fim = System.nanoTime() + 1000 * 10 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
        aFuriaDeUmMonologo();
        // Espera desligada (0 ms).
        queInsisteEmPartilhar(0);
    }

    public static void aFuriaDeUmMonologo() {
        System.out.println("A fúria de um monólogo");
    }

    // Tempo a esperar, em ms (0 para nao esperar).
    public static void queInsisteEmPartilhar(long timeoutMs) {
        System.out.println("Que insiste em partilhar");
        long fim = System.nanoTime() + timeoutMs * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
        masNaoEntendesPorque();
        adultosParaSempre();
        AnsiososPorSaber.ansiososPorSaber();
        AnsiososPorSaber.adultosParaSempre();
    }

    public static void masNaoEntendesPorque() {
        System.out.println("Mas não entendes porquê");
        masNaoEntendesPorque2();
        aiEstesSaoOsFilhosDaNacao();
    }

    public static void masNaoEntendesPorque2() {
        System.out.println("Mas não entendes porquê");
    }

    public static void aiEstesSaoOsFilhosDaNacao() {
        System.out.println("Ai estes são os filhos da nação");
    }

    public static void adultosParaSempre() {
        System.out.println("Adultos para sempre");
    }
}
