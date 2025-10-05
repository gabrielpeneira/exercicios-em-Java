/*Escreva em Java uma classe Contador, que encapsule um valor usado
para contagem de itens ou eventos. A classe deve oferecer métodos
que devem:
a) Zerar;
b) Incrementar;
c) Retornar o valor do contador.*/

public class Main{

    public static void main(String[] args) {
        
        Contador c1 = new Contador();

        c1.zerar();
        c1.incrementar(-5);
        c1.incrementar(8);
        System.out.println(c1.getValor());
        
    }
}