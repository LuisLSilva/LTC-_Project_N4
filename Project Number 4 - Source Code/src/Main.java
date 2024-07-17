import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        LinkedList memory = new LinkedList();

        do {

            try {
                System.out.println();
                System.out.println("01 - Criar um novo termo do polinómio.");
                System.out.println("02 - Remover um termo, dada a sua ordem,(expoente)");
                System.out.println("03 - Escrever o polinómio.");
                System.out.println("04 - Indicar o grau do polinómio.");
                System.out.println("05 - Indicar o número de termos do polinómio.");
                System.out.println("06 - Ordenar o polinómio por ordem decrescente do expoente.");
                System.out.println("07 - Calcular o valor do polinómio para um dado valor de x.");
                System.out.println("08 - Sair do programa.");

                System.out.println();
                System.out.print("Escolha uma opção:");
                Scanner input = new Scanner(System.in);
                int choice = input.nextInt();

                switch (choice) {
                    case 1:
                        System.out.println("[-- Criação de um termo --]");
                        memory.inserirTermo();
                        break;

                    case 2:
                        System.out.println("-- Remover um termo, dada a sua ordem [expoente]. --");
                        System.out.println();
                        memory.eliminarTermo();
                        break;

                    case 3:
                        System.out.println("[-- Escrever Polinómio. --]");
                        System.out.println();
                        memory.escreverPolinomioRec("", memory.getHead());
                        break;

                    case 4:
                        System.out.println("[-- Indicar grau de polinómio. --]");
                        System.out.println();

                        if(memory.listaVazia()){
                            break;
                        }

                        int num = memory.grauPolinomio();

                        System.out.println("O grau de polinómio:"+ num);
                        break;

                    case 5:
                        System.out.println("[-- Indicar o número de termos de Polinómio. --]");
                        System.out.println();

                        int numTermos = memory.numTermos();
                        System.out.println();

                        if(numTermos!=0){
                            System.out.println("O número de termo(s) do polinómio são:" + numTermos);
                        }
                        break;

                    case 6:
                        System.out.println("[-- Ordenação. --]");
                        System.out.println();

                        memory.ordenacaoPolinomio("", memory.getHead());
                        break;

                    case 7:
                        System.out.println("[-- O valor do polinómio em ordem de x inserido. --]");
                        System.out.println();

                        memory.valorPolinomio();
                        break;

                    case 8:
                        System.out.println("-- Programa terminado. --");
                        System.exit(0);
                        break;

                    default:
                        System.out.println("A opção que introduziu não existe. Por favor, escolha uma opção de 1 a 8.");
                }
            }
            catch(InputMismatchException e){
                System.out.println("A escolha é numérica. Por favor, introduza uma opção de 1 a 8.");
            }

        } while (true) ;
    }
}