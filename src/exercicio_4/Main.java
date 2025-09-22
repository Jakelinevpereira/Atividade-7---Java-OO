package exercicio_4;


import exercicio_3.Funcionario;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<IMeioTransporte> imeioTransportes = new ArrayList<>();
        IMeioTransporte carro  = new Carro(0, 80);
        IMeioTransporte bicicleta = new Bicicleta(0, 40);
        IMeioTransporte trem = new Trem(0, 100);

        imeioTransportes.add(carro);
        imeioTransportes.add(bicicleta);
        imeioTransportes.add(trem);

        for(IMeioTransporte transporte : imeioTransportes){
            System.out.println("---" + transporte.getClass().getSimpleName() + "---");

            try {
                transporte.acelerar();
                transporte.acelerar();
                transporte.frear();

                // TESTE:

                if (transporte instanceof Carro) {
                    Carro c = (Carro) transporte;
                    if (c.getVelocidade() == 10) {
                        System.out.println("[OK] Carro parou em 70km/h antes do limite");
                    } else {
                        System.out.println("[ERRO] Carro deveria estar em 70km/h, mas está em " + c.getVelocidade());
                    }
                }

                if (transporte instanceof Bicicleta) {
                    Bicicleta b = (Bicicleta) transporte;
                    if (b.getVelocidade() == 5) {
                        System.out.println("[OK] Bicicleta terminou em 5km/h");
                    } else {
                        System.out.println("[ERRO] Bicicleta deveria terminar em 5km/h, mas terminou em " + b.getVelocidade());
                    }
                }

                if (transporte instanceof Trem) {
                    Trem t = (Trem) transporte;
                    if (t.getVelocidade() == 20) {
                        System.out.println("[OK] Trem terminou em 20km/h");
                    } else {
                        System.out.println("[ERRO] Trem deveria terminar em 20km/h, mas terminou em " + t.getVelocidade());
                    }
                }

            }catch (IllegalArgumentException e){
                System.out.println("Erro: " + e.getMessage());
            }
        }

    }

}
