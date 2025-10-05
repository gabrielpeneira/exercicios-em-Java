
public class Contador {

    private int contador;

	Contador(){

        this.contador=0;
    }
    public void zerar() {
        this.contador=0;
    }

    public void incrementar(int i) {
        this.contador+=i;
    }

    public int getValor() {
        return this.contador;
    }

}
