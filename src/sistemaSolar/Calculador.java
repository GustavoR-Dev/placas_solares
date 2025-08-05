package sistemaSolar;

public class Calculador {

    private double latitude;
    private int mes;
    private String hemisferio;
    private String estacao;
    private double resultadoFinal;
    private double resultadoV;
    private double resultadoI;
    private double resultadoO;
    private double resultadoP;


    public void setLatitude(double latitude) {
        this.latitude = latitude;
    }

    public void setMes(int mes) {
        this.mes = mes;
    }

    public void setHemisferio(String hemisferio) {
        this.hemisferio = hemisferio;
    }

    // Método para calcular o ângulo ideal do painel solar
    public void CalculadoraAngulo() {
        // Calcula todos os ângulos baseados na latitude
        resultadoV = (Math.abs(latitude) * 0.9) - 23.5;
        resultadoO = Math.abs(latitude) - 2.5;
        resultadoI = (Math.abs(latitude) * 0.9) + 29;
        resultadoP = Math.abs(latitude) - 2.5;

        // Garante que o mínimo é 10 graus
        if (resultadoV < 10) resultadoV = 10;
        if (resultadoO < 10) resultadoO = 10;
        if (resultadoI < 10) resultadoI = 10;
        if (resultadoP < 10) resultadoP = 10;

        // Define a estação atual e o resultadoFinal com base no mês e hemisfério
        if ("Sul".equalsIgnoreCase(hemisferio)) {
            if (mes == 11 || mes == 0 || mes == 1) {
                estacao = "verão";
                resultadoFinal = resultadoV;
            } else if (mes == 2 || mes == 3 || mes == 4) {
                estacao = "outono";
                resultadoFinal = resultadoO;
            } else if (mes == 5 || mes == 6 || mes == 7) {
                estacao = "inverno";
                resultadoFinal = resultadoI;
            } else {
                estacao = "primavera";
                resultadoFinal = resultadoP;
            }
        } else if ("Norte".equalsIgnoreCase(hemisferio)) {
            if (mes == 11 || mes == 0 || mes == 1) {
                estacao = "inverno";
                resultadoFinal = resultadoI;
            } else if (mes == 2 || mes == 3 || mes == 4) {
                estacao = "primavera";
                resultadoFinal = resultadoP;
            } else if (mes == 5 || mes == 6 || mes == 7) {
                estacao = "verão";
                resultadoFinal = resultadoV;
            } else {
                estacao = "outono";
                resultadoFinal = resultadoO;
            }
        }

        // Exibe ângulo final atual (opcional)
        System.out.println("O ângulo ideal para os painéis solares é: " + Math.abs(resultadoFinal) + "°");
    }

    // Exibe os resultados finais
    public void ResultadoFinal() {
        System.out.println("No mês " + (mes + 1) + " a estação é " + estacao + ", o ângulo será alterado para: " + Math.abs(resultadoFinal));
        System.out.println("**************************************************************************************");
        System.out.println("Os ângulos ideais para as estações do hemisfério " + hemisferio + " ao longo do ano são: ");
        System.out.println("**************************************************************************************");
        System.out.println("VERÃO = " + Math.abs(resultadoV) + "° graus a partir da horizontal");
        System.out.println("INVERNO = " + Math.abs(resultadoI) + "° graus a partir da horizontal");
        System.out.println("OUTONO = " + Math.abs(resultadoO) + "° graus a partir da horizontal");
        System.out.println("PRIMAVERA = " + Math.abs(resultadoP) + "° graus a partir da horizontal");
    }
}
