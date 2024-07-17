import java.util.InputMismatchException;
import java.util.Scanner;

public class LinkedList {

    //Cabeça da lista
    private Node head;

    public LinkedList(){
        head = null;
    }

    private static class Node{
        private Node next;
        private Termo termo;

        public Node(Termo termo){
            this.termo = termo;
            this.next = null;
        }
    }

    //Método getter da cabeça da lista
    public Node getHead(){
        return this.head;
    }

    //Método que verifica se a lista está vazia ou não.
    public boolean listaVazia(){
        if(this.head == null){
            System.out.println("A lista de momento, se encontra vazia. Por favor, insira um termo.");
            return true;
        }
        return false;
    }

    // Método para inserir um termo na lista ligada
    public void inserirTermo(){

        //Nó de referência temporária, variáveis para expoente e coeficiente.
        Node refTemp;
        int expoente;
        double coeficiente;

        System.out.println();

        try{
            System.out.print("Introduza o coeficiente:");
            Scanner inputCoeficiente = new Scanner(System.in);
            coeficiente = inputCoeficiente.nextDouble();

            System.out.print("Introduza o expoente:");
            Scanner inputExpoente = new Scanner(System.in);
            expoente = inputExpoente.nextInt();
        }
        catch(InputMismatchException e){
            System.out.println();
            System.out.println("Criação de termo cancelado, necessita de introduzir um valor numérico.");
            return;
        }

        //Cria um termo novo com o coeficiente e expoente inserido.
        Termo termo = new Termo(coeficiente, expoente);

        //Se a lista estiver vazia, instancia um termo à cabeça da lista
        if(this.head==null) {
            refTemp = new Node(termo);
            head = refTemp;

            return;
        }

        //Se a lista já tiver um termo, então instancia o novo termo para a cabeça da lista e "empurra" o termo anterior para o fim da lista
        refTemp = new Node(termo);
        refTemp.next = head;
        head = refTemp;

        System.out.println();
        System.out.println("O Termo foi inserido com sucesso.");
    }

    //Método para eliminar termo do expoente inserido
    public void eliminarTermo(){

        int eliminarExp=0;

        //Verifica se a lista está vazia
        if(listaVazia()){
            return;
        }

        try {
            System.out.print("Indique o expoente do termo que quer eliminar:");
            Scanner inputTermo = new Scanner(System.in);
            eliminarExp = inputTermo.nextInt();
        }
        catch(InputMismatchException e){
            System.out.println();
            System.out.println("Eliminação de termo cancelado, necessita de introduzir um valor numérico.");
            return;
        }

        //Ciclo for que percorre os nós da lista ligada
        for(Node node = head; node!=null; node = node.next){

            //Eliminação do termo caso, o termo esteja a ser apontado pela a cabeça da lista
            if(eliminarExp == head.termo.expoente){
                head = head.next;
                System.out.println("O Termo foi removido com sucesso.");
                return;
            }
            //Eliminação de termo caso, o termo esteja após a cabeça da lista
            else if(node.next!=null && eliminarExp == node.next.termo.expoente){

                node.next = node.next.next;
                System.out.println("O Termo foi removido com sucesso.");
                return;
            }
        }

        System.out.println("O expoente do Termo que inseriu, não existe no polinómio.");
    }

    //Método que imprime o polinómio, usando recursividade
    public void escreverPolinomioRec(String prettyPolinomio, Node node){

        //Verifica se a lista está vazia
        if(listaVazia()){
            return;
        }

        if(node.next==null && node.termo.expoente !=0){
            prettyPolinomio += "("+node.termo.coeficiente + "x^" + node.termo.expoente+")";
            System.out.println("Polinónio: "+ prettyPolinomio);
            return;
        }
        else if(node.next==null && node.termo.expoente ==0){
            prettyPolinomio += "("+node.termo.coeficiente +")";
            System.out.println("Polinónio: "+ prettyPolinomio);
            return;
        }
        else if(node.next!=null && node.termo.expoente !=0){
            prettyPolinomio += "("+node.termo.coeficiente + "x^" + node.termo.expoente+")+";
        }
        else if(node.next!=null && node.termo.expoente ==0) {
            prettyPolinomio += "("+node.termo.coeficiente +")+";
        }

        escreverPolinomioRec(prettyPolinomio, node.next);
    }

    //Método que indica o grau do polinómio
    public int grauPolinomio() {

        int num = 0;

        for (Node node = head; node != null; node = node.next) {
            if (num < node.termo.expoente) {
                num = node.termo.expoente;
            }
        }

        return num;
    }

    //Método que indica o número de termos no polinómio
    public int numTermos(){

        if(listaVazia()){
            return 0;
        }

        int count=0;

        for (Node node = head; node != null; node = node.next) {
            count++;
        }

        return count;
    }

    //Método que orderna o polinómio por expoente em ordem decrescente.
    //Usado o algoritmo de ordenação BubbleSort
    public void ordenacaoPolinomio(String prettyPolinomio, Node node){

        if(listaVazia()){
            return;
        }

        int listaLength = numTermos();

        System.out.println();
        System.out.println("[Antes de Ordenação]:");
        escreverPolinomioRec(prettyPolinomio, node);

        for(int i=0; i<listaLength; i++) {
            for (node = head; node!= null; node = node.next) {

                if(node.next!=null && (node.termo.expoente < node.next.termo.expoente)){
                    Termo temp = node.next.termo;
                    node.next.termo = node.termo;
                    node.termo = temp;
                }
            }
        }

        System.out.println();
        System.out.println("[Depois de Ordenação]:");
        escreverPolinomioRec(prettyPolinomio, head);
    }

    //Método que calcula o valor total do polinómio, para um valor de inserido de x.
    public void valorPolinomio(){

        double total=0;
        int x=0;

        //Verifica se a lista está vazia
        if(listaVazia()){
            return;
        }

        if(grauPolinomio()!=0) {
            try {
                System.out.print("Introduza o valor de x:");
                Scanner inputX = new Scanner(System.in);
                x = inputX.nextInt();
            }
            catch (InputMismatchException e){
                System.out.println("Necessita de introduzir um valor numérico.");
                return;
            }
        }

        //Ciclo for que calcula termo a termo e faz o somatório dos valores na variável total
        for (Node node = head; node != null; node = node.next) {
            if (node.termo.expoente != 0) {
                total += Math.pow(node.termo.coeficiente * x, node.termo.expoente);
            } else {
                total += node.termo.coeficiente;
            }
        }
        System.out.println("O valor do polinómio dado valor de " + x + " : " + total);
    }
}
