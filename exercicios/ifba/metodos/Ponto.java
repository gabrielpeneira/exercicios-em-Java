public class Ponto {
    
    double x;
    double y;

    public Ponto(){
        this.x = 0;
        this.y = 0;
    }
    public Ponto(double x, double y){

        this.x = x;
        this.y = y;
    }
    public Ponto(Ponto d){

        this.x = d.x;
        this.y = d.y;
    }
    public double getX(){

        return this.x;
    }
    public double getY(){

        return this.y;
    }
    public void setX(double i){
        this.x= i;
    }
    public void setY(double i){
        this.y = i;
    }
    public void mover(){

        this.x = 0;
        this.y = 0;
    }
    public void mover(double x, double y){

        this.x = x;
        this.y = y;
    }
    public void mover(Ponto p){

        this.x = p.x;
        this.y = p.y;
    }
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true; // mesmo objeto
        if (obj == null || getClass() != obj.getClass()) return false;
        Ponto outro = (Ponto) obj;
        return Double.compare(outro.x, x) == 0 &&
               Double.compare(outro.y, y) == 0;
    }

    // Boa prática: sobrescrever hashCode quando sobrescreve equals
    @Override
    public int hashCode() {
        return java.util.Objects.hash(x, y);
    }
    @Override
    public String toString() {
        
        return "(x=" + x + " y=" + y + ")";
    }
    public double medeDistancia(Ponto p){

        double dx= this.x - p.x;
        double dy= this.y - p.y;
        return Math.sqrt(dx * dx + dy * dy);
    }
    public Ponto clone(){

        return new Ponto(this.x ,this.y);
    }
}
