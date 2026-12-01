//CLASSE: ARVORE
private int encontraAltura(No i){
    if(i == null) return 0;

    int hDir = encontraAltura(i.dir);
    int hEsq = encontraAltura(i.esq);

    int maior;
    if(hDir > hEsq) maior = hDir;
    else maior = hEsq;

    return 1 + maior;  //ERRO 1: sem o +1
}   



public int contarNosNaoBalanceados(){
    return contarNosNaoBalanceados(raiz);
}
public int contarNosNaoBalanceados(No i){
    //devo visitar a arvore inteira e verificar os nos alvos
    if(i == null){
        return 0;
    }

    int desbalanceadosDir = contarNosNaoBalanceados(i.dir);
    int desbalanceadosEsq = contarNosNaoBalanceados(i.esq);
    
    //o nó atual esta desbalanceado?
    int atual = 0;
    int fb = encontraAltura(i.dir) - encontraAltura(i.esq);
    if( fb > 1 || fb < -1) atual = 1;

    return atual + desbalanceadosDir + desbalanceadosEsq;
}