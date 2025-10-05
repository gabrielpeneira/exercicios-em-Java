public class NumeroComplexo {
    
    private int inteiro;
    private double fracao;
    
    public NumeroComplexo(int inteiro, double fracao){

        this.inteiro = inteiro;
        this.fracao = fracao;
    }
    @Override
    public String toString() {
        
        return "(inteiro=" + this.inteiro + " fracao=" + this.fracao + ")";
    }
    public void setInteiro(int i) {
        this.inteiro = i;
    }
    public void setFracao(double d) {
        this.fracao = d;
    }
    public int getInteiro() {
        return inteiro;
    }
    public double getFracao() {
        return fracao;
    }
    public void somar(NumeroComplexo n2) {
        this.inteiro += n2.inteiro;
        this.fracao += n2.fracao;
    }
    public void subtrair(NumeroComplexo n2) {
        this.inteiro -= n2.inteiro;
        this.fracao -= n2.fracao;
    }
    public double multiplica(NumeroComplexo n2) {
        // (a+bi) * (c+di) =
        //(ac−bd)+(ad+bc)i;
        double num1 = (inteiro * n2.inteiro) - (fracao * n2.fracao);
        double num2 = (inteiro * n2.inteiro) + (fracao * n2.fracao);
        return num1+num2;
    }
}
