/*
 * QUESTAO 4 - PARTE 1: COMPLEXIDADE DA INSERCAO NA TRIE
 *
 * Notacao:
 *   m = tamanho da string inserida (numero de niveis que a insercao desce)
 *   k = numero de filhos de um no (no maximo o tamanho do alfabeto, Σ)
 *
 * Ideia geral: inserir uma string de tamanho m na trie desce m niveis.
 * Em CADA nivel e preciso procurar o filho com o caractere s.charAt(i)
 * (pra saber se ele ja existe) e, se nao existir, criar e guardar esse filho.
 * Entao: custo total = m * (custo de achar/inserir UM filho na estrutura do no).
 *
 * ---------------------------------------------------------------------------
 * a) LISTA FLEXIVEL  ->  O(m * k)   (pior caso)
 *    - Para achar o filho com o caractere certo preciso percorrer a lista
 *      celula por celula (nao tem acesso direto nem ordem que ajude) -> O(k).
 *    - Se nao achar, inserir a nova celula (no fim, com ponteiro ultimo, ou
 *      no inicio) e O(1), mas so depois da busca, que ja custou O(k).
 *    - Fazendo isso em m niveis: m * O(k) = O(m * k).
 *    - Melhor caso: o filho procurado e sempre o primeiro da lista -> O(m).
 *    - Como k <= Σ e Σ e constante, assintoticamente da O(m), mas o fator
 *      k pesa (ex.: 26 ou 256 comparacoes por nivel no pior caso).
 *    + Vantagem: gasta memoria so com os filhos que existem.
 *
 * b) ARVORE BINARIA BALANCEADA (ex.: AVL)  ->  O(m * lg k)
 *    - Os filhos ficam ordenados pelo caractere numa AVL, cuja altura e
 *      Θ(lg k). Buscar o filho e inserir um novo (com rotacoes, que sao O(1))
 *      custa O(lg k) por nivel.
 *    - Em m niveis: m * O(lg k) = O(m * lg k).
 *    - Melhor que a lista quando o no tem muitos filhos; memoria proporcional
 *      a k (mais os ponteiros esq/dir e fator/altura de cada no).
 *
 * c) TABELA HASH  ->  O(m) no caso medio  /  O(m * k) no pior caso
 *    - Calcular hash(caractere) e acessar a posicao e O(1); com boa funcao
 *      de hash e poucas colisoes, buscar/inserir o filho e O(1) em media.
 *    - Em m niveis: m * O(1) = O(m).
 *    - Pior caso: todos os k filhos colidem na mesma posicao (ou o rehash
 *      percorre a tabela toda) -> O(k) por nivel -> O(m * k).
 *    - Custo de memoria: a tabela tem tamanho fixo mesmo com poucos filhos.
 *
 * Resumo:
 *   Estrutura dos filhos | por nivel        | insercao total
 *   ---------------------+------------------+--------------------------
 *   Lista flexivel       | O(k)             | O(m * k)
 *   AVL                  | O(lg k)          | O(m * lg k)
 *   Hash                 | O(1) medio       | O(m) medio, O(m * k) pior
 *   (vetor prox[] aula)  | O(1)             | O(m), mas Σ ponteiros por no
 */



