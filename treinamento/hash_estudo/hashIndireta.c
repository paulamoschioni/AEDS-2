#include <stdlib.h>
#define NULO -1
// CLASSE E MÉTODOS DE CÉLULA
typedef struct Celula{
    int elemento;
    struct Celula *prox;
}Celula;

Celula* inicializaCelula(int x){
    Celula *nova =  malloc (sizeof(Celula));
    nova->elemento = x;
    nova->prox = NULL;

    return nova;
}

// CLASSE E MÉTODOS DE LISTA
typedef struct Lista{
    Celula *primero;
    Celula *ultimo;
}Lista;

void inicializaLista(Lista *l){
    l->primero = inicializaCelula(NULO);   //celula cabeca
    l->ultimo = l->primero;
}

void inserirOrdenado(int x, Lista *lista){     //aqui ja manda a lista correta para procurar
    Celula *atual = lista->primero;   //comeca na cabeca
    //anda ate o proximo ser maior (ou acabar a lista)
    while(atual->prox != NULL && atual->prox->elemento < x){
        atual = atual->prox;
    }
    //insere uma vez so, depois de achar a posicao
    Celula *nova = inicializaCelula(x);
    nova->prox = atual->prox;
    atual->prox = nova;

    if(nova->prox == NULL){   //inseriu no fim
        lista->ultimo = nova;
    }
}

// CLASSE E MÉTODOS DE HASH INDIRETA
typedef struct HashIndireta{
    Lista *tabela;
    int m;
}HashIndireta;

void inicializaHash(HashIndireta *h, int m){
    h->m = m;
    h->tabela = malloc(m * sizeof(Lista));
    for(int i = 0; i < m; i++){
        inicializaLista(&h->tabela[i]);
    }
}

void inserir(int x, HashIndireta *h){
    int pos = x % h->m;
    inserirOrdenado(x, &h->tabela[pos]);
}
