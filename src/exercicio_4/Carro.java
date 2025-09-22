package exercicio_4;

public class Carro implements IMeioTransporte {
    private int velocidade;
    private int limitesVelocidade;

    public Carro(int velocidade, int limitesVelocidade) {
        this.velocidade = velocidade;
        this.limitesVelocidade = limitesVelocidade;
    }

    public int getVelocidade() {
        return velocidade;
    }

    @Override
    public void acelerar() {
        if(velocidade + 70 > limitesVelocidade){
            throw new IllegalArgumentException("O carro não pode ultrapassar o limite de velocidade!");
        }
        velocidade += 70;
        System.out.println("Carro acelerou! Velocidade atual: " + velocidade + "Km/h");

    }

    @Override
    public void frear() {
        if(velocidade - 10 < 0){
            throw new IllegalArgumentException("O carro não pode ter velocidade negativa!");
        }
        velocidade -= 10;
        System.out.println("Carro freou! Velocidade atual: " + velocidade + "km/h");
    }


    @Override
    public String toString() {
        return "Carro{" +
                "velocidade=" + velocidade +
                ", limitesVelocidade=" + limitesVelocidade +
                '}';
    }


}
