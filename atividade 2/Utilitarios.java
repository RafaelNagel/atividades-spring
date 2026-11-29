package atividade2;

public class Utilitarios {

    public static void duplica(Repositorio A, Repositorio B) {
        Pessoa pessoa = A.primeiro();

        while (pessoa != null) {
            B.guarda(pessoa);
            pessoa = A.proximo();
        }
    }

    public static void diferenca(Repositorio A, Repositorio B, Repositorio C) {
        Pessoa pessoa = A.primeiro();

        while (pessoa != null) {
            if (B.recupera(pessoa.getCpf()) == null) {
                C.guarda(pessoa);
            }

            pessoa = A.proximo();
        }
    }
}
