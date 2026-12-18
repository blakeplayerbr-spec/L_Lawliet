// DISCENTE : LEÔNIDAS CARVALHO DOS SANTOS(202621190001) : https://github.com/blakeplayerbr-spec
void main(){
    int escolha;
    int TotalCadastrado = 0;
    var QuantEst = new int[20];
    var nomeMed = new String[20];

    do {
        IO.println(" \n    MENU PRINCIPAL: ESTOQUE DA FARMÁCIA    \n 1 - Cadastrar Medicamentos; \n 2 - Exibir Medicamentos em Estoque: \n 3 - Buscar Medicamento \n 4 - Sair");
        escolha = Integer.parseInt(IO.readln("Escolha uma opção: "));
        switch (escolha){
            case 1:
                TotalCadastrado= Cads(nomeMed,QuantEst, TotalCadastrado);
                break;
            case 2:
                ExibirEst(nomeMed, QuantEst, TotalCadastrado);
                break;
            case 3:
             if (TotalCadastrado == 0) {
                IO.println("\n Nenhum medicamento cadastrado no momento.");
             } else {
                 String Medprocurado = IO.readln("\n Informe o nome do medicamento que deseja buscar: ");
               
                 int indice = buscaMed(nomeMed, TotalCadastrado, Medprocurado);                                
                 if (indice != -1) {
                    String situacao;
                    if (QuantEst[indice] < 10) {
                        situacao = "Repor Estoque";
                    } else {
                        situacao = "Disponível em Estoque";
                    }
                    IO.println("\n    MEDICAMENTO ENCONTRADO    \n");
                    
                    IO.println("Nome: " + nomeMed[indice]);
                    IO.println("Quantidade em Estoque: " + QuantEst[indice]);
                    IO.println("Situação: " + situacao);
                  } else {
                         IO.println("\nMedicamento '" + Medprocurado + "' não consta no estoque.");
                   }
             }
            break;
           
            case 4 : 
             IO.println("\n Encerrando programa...\n Até logo");
             break;
            default :
            IO.println("\n Opção Inválida, tente Novamente!");

        }
    } while (escolha != 4);
}

        int buscaSeq(String nomeMed[], int total, String Medprocurado){
            for (int i=0; i<total; i++){
                if ( nomeMed[i].equalsIgnoreCase(Medprocurado)){
                    return i;
                }
                
            }
            return -1;
        }


        int Cads(String nomeMed[], int QuantEst[], int totalAtual){
        int espacoDisp = 20 - totalAtual;
        if (espacoDisp <=0){
            IO.println("\n Limite Máximo de 20 medicamentos cadastrados atingido ");
            return totalAtual;
        }
        int quantCads = 0;

        do{

         quantCads = Integer.parseInt(IO.readln("\n Quantos medicamentos deseja cadastrar (1 a " + espacoDisp + " ) ? "));
         if (quantCads < 1 || quantCads > espacoDisp){
            IO.println("\n Valor inválido, digite um número entre 1 e " + espacoDisp + " !");
         }
        } while (quantCads < 1 || quantCads > espacoDisp);
        
        int LimiteF = quantCads + totalAtual;
        for (int i= totalAtual; i < LimiteF; i++){
            IO.println(" Cadastro do item " + (i +1) + " . ");

            String medicamento;
            boolean duplicado;
            do {
                medicamento = IO.readln(" Nome do  medicamento: ");
                if (buscaSeq (nomeMed, i, medicamento) != -1){
                    IO.println(" AVISO: \n Medicamento já cadastrado, informe um nome diferente ");
                    duplicado = true;
                } else { duplicado = false;

                }
            } while (duplicado);

            int quant = -1;
            do {
                quant = Integer.parseInt(IO.readln("\n Quantidade em estoque, deve ser obrigatoriamente uma quantia entre 0 e 500: "));
                if (quant <0 || quant > 500)  
                    IO.print("\n Quantidade inválida, a quantidade deve estar entre 0 e 500:\n ");
            } while (quant <0 || quant > 500);
            nomeMed[i] = medicamento;
            QuantEst[i] = quant;
        }
        OrdenarMed(nomeMed, QuantEst, LimiteF);

        IO.println("\n Cadastro e Ordenação concluídos: ");
        return LimiteF;

    }
    void OrdenarMed(String nomeMed[], int QuantEst[], int total){
        String aux;
         for (int i=0; i < total; i++)
            for (int j=i+1; j <total; j++)
              if (nomeMed[i].compareToIgnoreCase(nomeMed[j]) >0){
                aux = nomeMed[i];
                nomeMed[i] = nomeMed[j];
                nomeMed[j]= aux;
                int QuantM= QuantEst[i];
                QuantEst[i] = QuantEst[j];
                QuantEst[j] = QuantM;
             }    
     }
    void ExibirEst(String nomeMed[], int QuantEst[], int total){
        if (total ==0) {
            IO.println("\n Nenhum medicamento cadastrado até o momento. ");
            return;
        }
        IO.println("\n    MEDICAMENTOS EM ESTOQUE   \n");
        IO.println(" Nome - Quantidade - Situação\n");
        for (int i=0; i < total; i++){  
            String situacao;
             if (QuantEst[i] < 10){
                   situacao = "REPOR ESTOQUE ";
             } else {
                     situacao = "DISPONÍVEL  ";   }
        
        IO.println(nomeMed[i] + " - " + QuantEst[i] + " - " + situacao); }
    }
    int buscaMed(String nomeMed[], int total, String Medprocurado){ 
        int ini = 0;
        int fim = total - 1;
        boolean achou = false;
        int meio = 0;

        while (ini <= fim && !achou) {
            meio = (ini + fim) / 2;
            if (nomeMed[meio].equalsIgnoreCase(Medprocurado)){
                achou = true;
            } else if (Medprocurado.compareToIgnoreCase(nomeMed[meio]) < 0) {
                fim = meio -1;
            } else {
                ini = meio + 1;
            }
             if (achou) {
                 return meio;
             } else {
                 return -1;
             }
        }
                






