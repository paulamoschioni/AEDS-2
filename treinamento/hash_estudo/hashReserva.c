#define NULO -1
typedef struct HashReserva{
    int *tabela;
    int m;      //reserva + principal
    int tamReserva;
    int tamPrincipal;
    int contReserva;
}HashReserva;

void inicializa(int M, int p, int r, HashReserva *h){
    h->tabela = malloc (M*sizeof(int));
    h->m = M;
    h->tamPrincipal = p;
    h->tamReserva = r;
    h->contReserva = 0;

    for(int i = 0; i < M; i++){
        h->tabela[i] = NULO;
    }
}

int hash(int x, HashReserva *h){
    return x % h->tamPrincipal;
}

void inserir(int x, HashReserva *h){
    int pos = hash(x, h);

    //tenta na principal
    if(h->tabela[pos] == NULO){
        h->tabela[pos] = x;
    }
    else if(h->contReserva < h->tamReserva){
        h->tabela[h->tamPrincipal + h->contReserva] = x;
        h->contReserva++;
    }
    else{
        printf("erro");
    }
}

int buscar(int x, HashReserva *h){
    for(int i = 0; i < h->m; i++){
        if(h->tabela[i] == x) return i;
    }
    return -1;
}

void remover(int x, HashReserva *h){
    int pos = hash(x, h);
    int fimReserva = h->tamPrincipal + h->contReserva;

    //CASO 1: ta na principal, remove e prove alguem da reserva com mesmo hash
    if(h->tabela[pos] == x){
        h->tabela[pos] = NULO;
        for(int i = h->tamPrincipal; i < fimReserva; i++){
            if(hash(h->tabela[i], h) == pos){
                h->tabela[pos] = h->tabela[i];
                //tapa o buraco com o ultimo da reserva
                h->tabela[i] = h->tabela[fimReserva - 1];
                h->tabela[fimReserva - 1] = NULO;
                h->contReserva--;
                break;
            }
        }
    }
    else{
        //CASO 2: x pode estar na reserva
        for(int i = h->tamPrincipal; i < fimReserva; i++){
            if(h->tabela[i] == x){
                h->tabela[i] = h->tabela[fimReserva - 1];
                h->tabela[fimReserva - 1] = NULO;
                h->contReserva--;
                break;
            }
        }
    }
    
}