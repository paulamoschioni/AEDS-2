//classe: Hibrida
public boolean pesquisar(int x){
    //TENTATIVA 1: busca na T1
    int pos1 = t1.hashT1(x);                 //ERRO 1: hashT1 e tabela sao da classe T1 -> usar t1.hashT1 / t1.tabela
    CelulaT1 celula = t1.tabela[pos1];

    if(celula == null) return false;         //posicao vazia: x nao foi inserido em lugar nenhum
    if(celula.item == x) return true;

    // TENTATIVA 2: busca na T2 DAQUELA celula (cada CelulaT1 tem a sua T2)
    T2 t2 = celula.t2;                       //ERRO 2: nao existe "tabela.t2", a T2 vem de t1.tabela[pos].t2
    if(t2 == null) return false;

    if(estaNaT2(x, t2)) return true;

    // TENTATIVA 3: busca na T3 (virtual)
    if(t2.t3 == null) return false;

    return estaNaT3(x, t2.t3);               //ERRO 3: faltava retornar algo no fim do metodo (nao compilava)
}

private boolean estaNaT2(int x, T2 t2){
    int pos = t2.hashT2(x);
    if(t2.tabela[pos] == x) return true;

    int pos2 = t2.rehashT2(x);               //ERRO 4: o metodo se chama rehashT2, nao rehash
    if(t2.tabela[pos2] == x) return true;

    return false;
}

//T3 e virtual: so decide se procura na arvore ou na lista
//(so procura em UMA das duas -> mais eficiente)
private boolean estaNaT3(int x, T3 t3){
    if(t3.hashT3(x) == 0){
        return estaNaArvore(x, t3.raiz);     //0 -> arvore binaria
    }
    else{
        return estaNaLista(x, t3.primeiro);  //1 -> lista
    }
    //ERRO 5: com "else if(pos == 1)" o compilador acha que pode nao ter return -> use else
}

//pesquisa na arvore binaria de busca: O(log n) se balanceada
private boolean estaNaArvore(int x, No i){
    if(i == null) return false;
    else if(x == i.elemento) return true;
    else if(x > i.elemento) return estaNaArvore(x, i.dir);   //ERRO 6: faltava o "return" na chamada recursiva
    else return estaNaArvore(x, i.esq);                      //        (o resultado era descartado e sempre dava false)
}

//pesquisa na lista COM CELULA CABECA
private boolean estaNaLista(int x, Celula primeiro){
    for(Celula j = primeiro.prox; j != null; j = j.prox){    //ERRO 7: primeiro e a cabeca (nao guarda valor) -> comeca em primeiro.prox
        if(j.elemento == x) return true;
    }
    return false;
}
