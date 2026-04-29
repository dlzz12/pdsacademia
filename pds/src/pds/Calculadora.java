package pds;

public class Calculadora{

    public static double calcular(String plano, String duracao, String frequencia) {
        double valorBase = 0;

        switch (plano) {
            case "Basico":
                valorBase = 80;
                break;
            case "Intermediario":
                valorBase = 120;
                break;
            case "Premium":
                valorBase = 180;
                break;
        }


        if (frequencia.equals("3x")) {
            valorBase *= 1.20;
        } else if (frequencia.equals("5x")) {
            valorBase *= 1.50;
        }

    
        if (duracao.equals("Semestral")) {
            valorBase *= 0.90;
        } else if (duracao.equals("Anual")) {
            valorBase *= 0.80;
        }

        return valorBase;
    }
}