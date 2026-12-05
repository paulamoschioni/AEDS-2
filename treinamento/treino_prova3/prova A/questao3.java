public Trie intersecao(Trie a1, Trie a2) {
    Trie resp = new Trie();                       // Trie da resposta, começa vazia
    intersecao(a1.raiz, a2.raiz, "", resp);       // começa nas duas raízes com caminho vazio
    return resp;
}

private void intersecao(No no1, No no2, String caminho, Trie resp) {
    for (int i = 0; i < no1.tamanho; i++) {       // testa cada caractere possível
        if ( no1.prox[i] != null && no2.prox[i] != null ) {             // LACUNA 1: as duas têm filho na posição i?
            No f1 = no1.prox[i];
            No f2 = no2.prox[i];
            String novo = caminho + f1.elemento;     // LACUNA 2: como transformar i (int) em char?

            if (f1.folha && f2.folha ) {                     // LACUNA 3: as duas palavras terminam aqui?
                resp.inserir(novo);
            } else if ( !f1.folha && !f2.folha ) {              // LACUNA 4: nenhuma terminou, então dá pra descer
                intersecao(f1, f2, novo, resp);   // chamada recursiva
            }
        }
    }
}