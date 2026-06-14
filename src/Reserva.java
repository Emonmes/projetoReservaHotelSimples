public class Reserva {
    String nomeHospede;
    String cpf;
    String tipoQuarto;
    int numeroDias;
    double valorDiaria;

    public Reserva (String nomeHospede, String cpf, String tipoQuarto, int numeroDias){

       this.nomeHospede = nomeHospede;
       this.tipoQuarto = tipoQuarto;
       this.numeroDias = numeroDias;
       this.cpf = cpf;

       // diferenciar tipos de quarto com o switch
        switch (tipoQuarto.toLowerCase()) {
            case "standard":
                this.valorDiaria = 70.50;
                break;
            case "luxo":
                this.valorDiaria = 150.00;
                break;
            case "presidencial":
                this.valorDiaria = 300.00;
                break;
            default:
                this.valorDiaria = 70.50;
                break;
        }



    }







    //calculo de valor total do preco da estadia
public double calcularValorTotal(){
        return numeroDias * valorDiaria;
}




//metodo tostring para retorna de forma mais organizada os dados
    @Override
    public String toString() {
        return " Reserva{" +
                "Nome do hospede: " + nomeHospede +
                ", Dias de hospedagem: " + numeroDias +
                ", valor total:" + calcularValorTotal() +
                "}\n";

    }





    // getters and setters
    public double getValorDiaria() {
        return valorDiaria;
    }

    public int getNumeroDias() {
        return numeroDias;
    }

    public String getNomeHospede() {
        return nomeHospede;
    }

    public String getTipoQuarto() {
        return tipoQuarto;
    }

    public void setNomeHospede(String nomeHospede) {
        this.nomeHospede = nomeHospede;
    }

    public void setNumeroDias(int numeroDias) {
        this.numeroDias = numeroDias;
    }

    public void setTipoQuarto(String tipoQuarto) {
        this.tipoQuarto = tipoQuarto;
    }

    public void setValorDiaria(double valorDiaria) {
        this.valorDiaria = valorDiaria;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public String getCpf() {
        return cpf;
    }
}
