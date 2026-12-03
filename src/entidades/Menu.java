package entidades;

import java.util.Scanner;

public class Menu {


    private final Scanner sc = new Scanner(System.in) ;

    private Nota nota ;

    public void abrirMenu(){

        boolean validacao = true ;

        while (validacao){

        System.out.println("MENU");
        System.out.println("1 - Adicionar Nota");
        System.out.println("2 - Notas do dia");
        System.out.println("3 - Pesquisar Notas");
        System.out.println("4 - Fechar Programa");

            if (!sc.hasNextInt()){
                System.out.println("\nOpção Invalida");
                System.out.println("Digite apenas numeros Inteiros\n");
                sc.nextLine() ;
            }else {
                int option  = sc.nextInt() ;

                if (option < 1 || option > 4){
                    System.out.println("\nDeve ser escolhido apenas opções de 1 a 4\n");
                }else{

                    validacao = false ;

                    switch (option){
                        case 1:
                            adicionarNota();
                            break;
                        case 2:
                            exibirNotaDoDia();
                            break;
                        case 3:
                            pesquisarNotas();
                            break;
                        case 4:
                            fecharPrograma();
                            break;
                    }
                }
            }
            }




    }

    private void adicionarNota(){
        sc.nextLine();
        String anotacao = sc.nextLine();
        nota = new Nota() ;
        nota.adicionarNota(anotacao);

        abrirMenu();

    }
    private void exibirNotaDoDia(){
        System.out.println("nota do dia ...");
    }
    private void pesquisarNotas(){
        System.out.println(" pesquisar notas ...");
    }
    private String buscarNota(){

        return "ainda sem funcionalidade " ;
    }

    private void fecharPrograma(){
        System.out.println("fechando o programa ...");
    }

}
