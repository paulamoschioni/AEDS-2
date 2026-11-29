#define NULO -1
typedef struct HashRehash{
    int *tabela;
    int m;
}HashRehash;

void inicializar(int M, HashRehash *h){
    h->tabela = malloc (M * sizeof(int));
    h->m = M;

    for(int i = 0; i < M; i++) h->tabela[i] = NULO;
}

int hash(int x, HashRehash *h){
    return x % h->m;
}

int rehash(int x, HashRehash *h){
    return (hash(x, h) + 1) % h->m;
}

void inserir(int x, HashRehash *h){
    int pos = hash(x, h);

    //TENTA INSERIR NA PRINCIPAL
    if(h->tabela[pos] == NULO){
        h->tabela[pos] = x;    
    }
    //REHASH ESTA LIVRE
    else if(h->tabela[rehash(x,h)] == NULO){
        h->tabela[rehash(x,h)] = x;
    }
    else{
        printf("erro");
    }
}
