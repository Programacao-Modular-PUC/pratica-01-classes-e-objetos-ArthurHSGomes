/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package trianguloretangulo;

public class TrianguloRetangulo {
     public double h;
     public double c1;
     public double c2;
     
     public double
             CalcularHipotenusa(double cateto1, double cateto2){
                 this.c1 = cateto1;
                 this.c1 = cateto2;
                 
                 this.h =
             Math.sqrt(Math.pow(this.c1, 2) + 
             Math.pow(this.c2, 2));
                 return this.h;
             }
             
             public double CalcularArea(double cateto1, double cateto2){
                 return (cateto1 * cateto2) / 2.0;
             }
                         
    public static void main(String[] args) {
        
        TrianguloRetangulo triangulo = new TrianguloRetangulo();       
        
        double medidaC1 = 3.0;
        double medidaC2 = 4.0;
        
        double hipotenusa =
                triangulo.CalcularHipotenusa(medidaC1, medidaC2);
        
        double area;
         area = triangulo.CalcularArea(medidaC1, medidaC2);
        
        System.out.println("Medidas dos catetos: "+ medidaC1 + " e " + medidaC2);
        System.out.println("Hipotenusa calculada: "+ hipotenusa);
        System.out.println("Area dos triangulos: "+ area);
          
    }
    
}
