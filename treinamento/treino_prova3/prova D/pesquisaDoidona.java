//classe: Doidona
public boolean pesquisar(String nome){
    int ultimo = (nome.length() - 1);
    //primeiro: busca a primeira letra na arvore doidona
    No letra = buscaNoLetra(raiz, nome.charAt(0));     //ERRO 1: deveria ser nome.charAt(0) e coloquei 0

    //segundo: primeiro tenta hashT, dps  rehashT1
    int posNaHashT1 = buscaHashT1(nome, nome.charAt(ultimo), letra.t1);
    
    if(posNaHashT1 == -1){
    //terceiro: acessa a lista de palavras do no letra
        boolean posNaLista = buscaLista(nome, letra.t1.t2);   //manda a posicao que seria equivalente a area reserva

        return posNaLista;
    }
    else{
        return true; //ja achou na T1
    }
}


//busca No da primeira letra (A-B-C-D ...)
private No buscaNoLetra(No i, char alvo){
    if(i == null) return null;
    else if(i.caracter == alvo) return i;
    else if(alvo > i.caracter) return buscaNoLetra(i.dir, alvo);
    else return buscaNoLetra(i.esq, alvo);
}

//busca na hash T1 do o letra encontrado
private int buscaHashT1(String nome, char alvo, T1 tabela1){
    int pos1 = tabela1.hashT1(alvo);
    if(tabela1.palavras[pos1].equals(nome)) return pos1;       //ERRO 2: deve-se inverter, o correto é: nome.equals(tabela1.palavras[pos1])
    
    int pos2 = tabela1.rehashT1(alvo);
    if(tabela1.palavras[pos2].equals(nome)) return pos2;       //ERRO 2: deve-se inverter, o correto é: nome.equals(tabela1.palavras[pos1])

    return -1;
}


private boolean buscaLista(String nome, T2 lista){
    int tam = nome.length();

    int pos = lista.hashT2(tam);   //busca a posicao da lista para percorrer

    for(Celula i = lista.celulast2[pos].inicio; i != null; i = i.prox){  //procura nome dentro da lista "reserva"
        if(i.palavra.equals(nome)) return true;
    }

    return false;
}