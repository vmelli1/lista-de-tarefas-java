import  java.util.Scanner;
import java.util.ArrayList;


public class projeto {
    public static void main(String[]args){

        Scanner sc = new Scanner(System.in);
        ArrayList<String> tarefas = new ArrayList<>();
        int opcao = 0;

        while (opcao != 3){
            System.out.println("===MENU===");
            System.out.println("1 - adicionar tarefa");
            System.out.println("2 - Listar tarefas");
            System.out.println("3 - Sair");
            System.out.print("4 - remover tarefa ");

            opcao = sc.nextInt(); // ler a opção do usuario
            sc.nextLine(); // consome a quebra de linha 

            switch (opcao){
                case 1 : 
                System.out.println("Digite a descrição da tarefa: ");
                String tarefa = sc.nextLine();
                tarefas.add(tarefa);
                System.out.println("Tarefa adicionada");

                break;

                case 2:
                if(tarefas.isEmpty()){
                    System.out.println("Nenhuma tarefa cadastrada");
                } else {
                    for (int i = 0; i <tarefas.size(); i++ ){ 
                        System.out.println((i+1)+ " - " + tarefas.get(i));
                    }
                }

                break;

                case 3:
                System.out.println("Saindod o sistema");
                break;
                

                case 4 :
                    if(tarefas.isEmpty()){
                        System.out.println("Nenhuma tarefa cadastrada");
                    } else {
                        System.out.println("tarefas cadastrada: ");
                        for ( int i = 0; i < tarefas.size(); i++){
                            System.out.println((i+1) + " - " + tarefas.get(i));
                        }

                    System.out.println(" Digite o número da tarefa que deseja remover: ");
                    int numRemover = sc.nextInt();
                    sc.nextLine();

                    if(numRemover >=1 && numRemover <= tarefas.size()){
                        tarefas.remove(numRemover -1 );
                        System.out.println(" Tarefa removida com sucesso");
                    }else {
                        System.out.println("numero invalido");
                    }

                    }
                        break;
                
            }
            
        }

        

    }
}
