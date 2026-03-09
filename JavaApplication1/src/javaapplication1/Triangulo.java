package javaapplication1;

public class Triangulo {
    
    private double h; // hipotenusa
    private double c1; // cate 1 
    private double c2; // cate 2 
    
    private double a; //altura
    private double b;//base 

    public double getA() {
        return a;
    }
        

    public void setA(double a) {
        this.a = a;
    }

    public double getB() {
        return b;
    }

    public void setB(double b) {
        this.b = b;
    }

    public double getH() {
        return h;
    }

    public void setH(double h) {
        this.h = h;
    }

    public double getC1() {
        return c1;
    }

    public void setC1(double c1) {
        this.c1 = c1;
    }

    public double getC2() {
        return c2;
    }

    public void setC2(double c2) {
        this.c2 = c2;
    }
    
    
    public double CalculaArea(){
        return (getA()*getB())/2;
    }
    
    public double CalculaHipotenusa(){
        h = Math.sqrt( Math.pow(getC1(),2)+ Math.pow(getC2(),2));
        return h;
    }

   
    
}
