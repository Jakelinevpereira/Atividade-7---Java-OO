package exercicio_4;

public class Bicicleta implements IMeioTransporte{

    private int velocidade;
    private int limitesVelocidade;

    public Bicicleta(int velocidade, int limitesVelocidade) {
        this.velocidade = velocidade;
        this.limitesVelocidade = limitesVelocidade;
    }

    public int getVelocidade() {
        return velocidade;
    }

    @Override
    public void acelerar() {
        if(velocidade + 5 > limitesVelocidade){
            throw new IllegalArgumentException("A bicicleta não pode ultrapassar o limite de velocidade!");
        }
        velocidade += 5;
        System.out.println("Bicicleta acelerou! Velocidade atual: " + velocidade + "Km/h");

    }

    @Override
    public void frear() {
        if(velocidade - 5 < 0){
            throw new IllegalArgumentException("A bicicleta não pode ter velocidade negativa!");
        }
        velocidade -= 5;
        System.out.println("Bicicleta freou! Velocidade atual: " + velocidade + "km/h");
    }

    @Override
    public String toString() {
        return "Bicicleta{" +
                "velocidade=" + velocidade +
                ", limitesVelocidade=" + limitesVelocidade +
                '}';
    }
}
