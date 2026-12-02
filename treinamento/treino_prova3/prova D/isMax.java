// complexidade : O(n)
// CLASSE ARVORE
private int log(int num){
    int resp = 0;
    while(num > 1){
        num = num/2;
        resp++;
    }
        return resp;
}

public boolean isMax(double valor){
    int qtdeNos = contaNos(raiz);
    int h = altura(raiz);

    boolean resp = false;
    double conta = valor * log(qtdeNos);
    if(h <= conta) resp = true;

    return resp;
}

private int altura(No i){
    if(i == null) return 0;

    int hDir = altura(i.dir);
    int hEsq = altura(i.esq);

    int maior;
    if(hDir > hEsq) maior = hDir;
    else maior = hEsq;

    return 1 + maior;
}

private int contaNos(No i){
    if(i == null) return 0;

    int nDir = contaNos(i.dir);
    int nEsq = contaNos(i.esq);

    return 1 + nDir + nEsq;
}