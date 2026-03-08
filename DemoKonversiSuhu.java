/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Sri Dayanti
 */
public class DemoKonversiSuhu {
    public static void main(String[] args) {
        
        KonversiSuhu2 suhu = new KonversiSuhu2();
        
        double c = 25;
        
        System.out.println("Celcius ke Fahrenheit : " + suhu.celciusToFahrenheit(c));
        System.out.println("Celcius ke Reamur     : " + suhu.celciusToReamur(c));
        System.out.println("Fahrenheit ke Reamur  : " + suhu.fahrenheitToReamur(77));
    }
}

