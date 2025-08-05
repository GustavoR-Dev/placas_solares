package sistemaSolar;

public class Bateria {
    private int clima;
    private int qtdPessoas;
    private double kwhPessoa;
    private int qtdPaineis;
    private double taxaE;
    private double kwhPainel;
    private double consumo;
    private double producao;
    private double saldoKWH;
    private String tipoConsumo;

    public int getClima() {
        return this.clima;
     }
    public int getQtdPessoas() { 
        return this.qtdPessoas; 
    }
    public double getKwhPessoa() { 
        return this.kwhPessoa; 
    }
    public int getQtdPaineis() { 
        return this.qtdPaineis; 
    }
    public double getTaxaE() { 
        return this.taxaE; 
    }
    public double getKwhPainel() { 
        return this.kwhPainel; 
    }
    public double getConsumo() { 
        return this.consumo; 
    }
    public double getProducao() { 
        return this.producao; 
    }
    public double getSaldoKWH() { 
        return this.saldoKWH; 
    }
    public String getTipoConsumo() { 
        return this.tipoConsumo; 
    }


    public void setClima(int cli) { 
        clima = cli; 
    }
    public void setQtdPessoas(int pessoas) { 
        qtdPessoas = pessoas; 
    }
    public void setKwhPessoa(double kwhPes) { 
        kwhPessoa = kwhPes; 
    }
    public void setQtdPaineis(int paineis) { 
        qtdPaineis = paineis; 
    }
    public void setTaxaE(double taxa) { 
        taxaE = taxa; 
    }
    public void setKwhPainel(double kwhPai) { 
        kwhPainel = kwhPai; 
    }
    public void setConsumo(double c) { 
        consumo = c; 
    }
    public void setProducao(double p) { 
        producao = p; 
    }
    public void setSaldoKWH(double s) { 
        saldoKWH = s; 
    }
    public void setTipoConsumo(String tc) { 
        tipoConsumo = tc; 
    }


    public void escolherClima() {
        String[] escolha = {"Ensolarado", "Nublado", "Chuvoso"};
        int indice = getClima() - 1;

        if (indice >= 0 && indice < escolha.length) {
            System.out.println("O clima selecionado foi: " + escolha[indice]);
        } else {
            System.out.println("Clima inválido.");
        }
    }

    public void calcularConsumo() {
        // Ajustando a produção de energia com base no clima
        double fatorClima = 1.0;
        switch (clima) {
            case 1: // Ensolarado
                fatorClima = 1.0;
                break;
            case 2: // Nublado
                fatorClima = 0.7;
                break;
            case 3: // Chuvoso
                fatorClima = 0.4;
                break;
            default:
                fatorClima = 1.0;
                break;
        }

        producao = (qtdPaineis * kwhPainel * fatorClima) * taxaE * 30;
        consumo = qtdPessoas * kwhPessoa;

        if (producao == consumo) {
            tipoConsumo = "AUTOSSUFICIENTE";
        } else if (producao > consumo) {
            tipoConsumo = "DEVOLVE À REDE";
        } else {
            tipoConsumo = "USA DA REDE";
        }
    }

    public void saldoMensal() {
        saldoKWH = (producao - consumo);
    }
}
