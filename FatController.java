package controller;

public class FatController {
    private PilhaInt pilha = new PilhaInt();

    public int fatorial(int n) throws Exception {
        if (n < 0 || n > 10) throw new IllegalArgumentException("0 ≤ n ≤ 10");

        // empilha de n até 1
        for (int i = n; i >= 1; i--) {
            pilha.push(i);
        }

        int resultado = 1;
        while (!pilha.isEmpty()) {
            resultado *= pilha.pop();
        }

        return resultado;
    }
}

