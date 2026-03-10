package Exercicio2;

public class Pessoa {
    private String nome;
    private String sobrenome;
    private int idade;
    private double altura;
    private double peso;
    private double imc;

    public double getImc() {
        return imc;
    }

    public void setImc(double imc) {
        this.imc = imc;
    }

    public double getPeso() {
        return peso;
    }

    public void setPeso(double peso) {
        this.peso = peso;
    }

    public double getAltura() {
        return altura;
    }

    public void setAltura(double altura) {
        this.altura = altura;
    }

    public int getIdade() {
        return idade;
    }

    public void setIdade(int idade) {
        this.idade = idade;
    }

    public String getSobrenome() {
        return sobrenome;
    }

    public void setSobrenome(String sobrenome) {
        this.sobrenome = sobrenome;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }


    public double CalculaIMC(){
        this.imc = this.getPeso() / Math.pow(this.getAltura(),2);
        return this.imc;
    }

    public void MostraIMC(){
        System.out.println("Seu IMC é " + this.CalculaIMC());
    }

        public void informaObesidade(){
                if (getImc()<18.5){
                    System.out.println("Abaixo do peso");
                }
                if (getImc()>=18.5 && getImc()<=24.9){
                    System.out.println("Peso normal");
                }
                if (getImc()>=25.0 && getImc()<=29.9){
                    System.out.println("Sobrepeso");
                }
                if (getImc()>=30.0 && getImc()<=34.9){
                    System.out.println("Obesidade grau 1");
                }
                if (getImc()>=35.0 && getImc()<=39.9){
                System.out.println("Obesidade grau 2");
                }
                if (getImc()>40){
                    System.out.println("Obesidade grau 3");
                }

        }





}
