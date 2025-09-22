package exercicio_4;

public class Trem implements IMeioTransporte{

    private int velocidade;
    private int limitesVelocidade;

    public Trem(int velocidade, int limitesVelocidade) {
        this.velocidade = velocidade;
        this.limitesVelocidade = limitesVelocidade;
    }

    public int getVelocidade() {
        return velocidade;
    }

    @Override
    public void acelerar() {
        if(velocidade + 20 > limitesVelocidade){
            throw new IllegalArgumentException("O trem não pode ultrapassar o limite de velocidade!");
        }
        velocidade += 20;
        System.out.println("O trem acelerou! Velocidade atual: " + velocidade + "Km/h");

    }

    @Override
    public void frear() {
        if(velocidade - 20 < 0){
            throw new IllegalArgumentException("O trem não pode ter velocidade negativa!");
        }
        velocidade -= 20;
        System.out.println("O trem freou! Velocidade atual: " + velocidade + "km/h");
    }

    @Override
    public String toString() {
        return "Trem{" +
                "velocidade=" + velocidade +
                ", limitesVelocidade=" + limitesVelocidade +
                '}';
    }
}
