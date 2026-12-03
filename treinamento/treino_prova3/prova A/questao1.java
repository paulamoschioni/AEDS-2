//classe Doidona
public void inserir(int x){
    //TENTATIVA 1: hash T1
    int pos1 = hashT1(x);
    if(t1[pos1].elemento == -1){
        t1[pos1].elemento = x;
    }
    else{
        HashT2 t2 = t1[pos1].t2;   //atalho pra nao repetir t1[pos1].t2 toda hora

    //TENTATIVA 2: hash t2 de t1[pos1] por hashT2
        int pos2 = t2.hashT2(x);
        if(t2.tab[pos2] == -1){
            t2.tab[pos2] = x;
        }
        else{

    //TENTATIVA 3: hash t2 de t1[pos1] por rehashT2
            int pos3 = t2.rehashT2(x);
            if(t2.tab[pos3] == -1){
                t2.tab[pos3] = x;
            }
            else{

    //TENTATIVA 4: T3 virtual -> hashT3 decide lista (0) ou arvore (1)
                int pos4 = t2.hashT3(x);

    //TENTATIVA 5: insere no final da lista T3
                if(pos4 == 0){
                    Celula nova = new Celula(x);
                    if(t2.primeiroT3 == null){          //ERRO 1: lista vazia -> ultimoT3 e null, dava NullPointerException
                        t2.primeiroT3 = t2.ultimoT3 = nova;
                    }
                    else{
                        t2.ultimoT3.prox = nova;
                        t2.ultimoT3 = nova;
                    }
                }

    //TENTATIVA 6: insere na arvore T3
                else{
                    t2.raizT3 = inserirArvoreT3(x, t2.raizT3);   //ERRO 2: tem que passar a raiz da T2 desse t1[pos1]
                }
            }
        }
    }
}

//ERRO 3: o enunciado proibe usar a classe Arvore -> o metodo fica na propria Doidona e recebe a raiz
//ERRO 4: o metodo recursivo era void mas retornava No; precisa retornar No e "return i" no final
private No inserirArvoreT3(int x, No i){
    if(i == null){
        i = new No(x);
    }
    else if(x > i.elemento){
        i.dir = inserirArvoreT3(x, i.dir);
    }
    else if(x < i.elemento){
        i.esq = inserirArvoreT3(x, i.esq);
    }
    else{
        System.out.println("Erro: elemento repetido");   
    }
    return i;
}
