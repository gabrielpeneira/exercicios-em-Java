/*2) Escreva em Java uma classe Ponto2D que represente um ponto no plano
cartesiano. Além dos atributos por você identificados, a classe
deve oferecer os seguintes membros:
a) Construtores sobrecarregados que permitam a inicialização do
ponto:
i) Por default (sem parâmetros) na origem do espaço 2D;
ii) Num local indicado por dois parâmetros do tipo double
(indicando o valor de abcissa e ordenada do ponto que está
sendo criado);
iii) Em um local indicado por outro ponto.
b) Métodos de acesso (getter/setter) dos atributos do ponto;
c) Métodos sobrecarregados de movimentação do ponto com os mesmos
parâmetros indicados para os construtores;
d) Método de comparação semântica do ponto (equals);
e) Método de representação do objeto como String;
f) Método que permita calcular a distância do ponto que recebe a
mensagem, para outro ponto;
g) Método que permita a criação de um novo ponto no mesmo local do
ponto que recebeu a mensagem (clone);*/
public class Main {

    public static void main(String[] args) {

        Ponto d1 = new Ponto();
        Ponto d2 = new Ponto(2.2, 1);
        Ponto d3 = new Ponto(d2);

        System.out.println(d1.x + " " + d1.y);
        d2.setX(5);
        d2.setY(8);
        System.out.println(d2.x + " " + d2.y);
        d2.mover(50, 30);
        System.out.println(d3.x + " " + d3.y);
        System.out.println(d2.x + " " + d2.y);
        d3.mover();
        System.out.println(d1.equals(d3));
        System.out.println(d1.toString());
        System.out.println(d2.medeDistancia(d3));
        Ponto d4 = d2.clone();
        System.out.println(d4.toString());
    }
}