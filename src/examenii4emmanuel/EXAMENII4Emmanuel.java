package examenii4emmanuel;

import java.util.Scanner;

/**
 * EXAMEN Unidad II POO
 * Calculadora de limite de credito
 * Emmanuel Ponce Humildad
 * fecha: 31/10/2025
 */
public class EXAMENII4Emmanuel 
{//inicio de la clase principal

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) 
    {//inicio del main
        
        //creacion del objeto tipo scanner
        Scanner entrada = new Scanner (System.in);        
        
        //creacion de la bandera 
        int bandera;
        System.out.println("###### CALCULADORA DE LIMITE DE CREDITO ####");
        
        do
        {
            //Mensajes
            //escaneo de datos para mandarlos al constructod el objeto
            System.out.print("\nNo. de cuenta: ");
            int numeroCuenta = entrada.nextInt();
            System.out.print("Saldo Inicial: ");
            double saldoInicial = entrada.nextInt();
            System.out.print("Cargos del mes: ");
            double cargos = entrada.nextInt();
            System.out.print("Credito del mes: ");
            double credito = entrada.nextInt();
            System.out.print("Limite de Credito: ");
            double limiteCredito = entrada.nextInt();  
            
            //creacion del objeto ControlCredito
            ControlCredito credito1 = new ControlCredito(numeroCuenta, saldoInicial, cargos ,credito, limiteCredito);
            
            //imprimir el valor string retornado por el metodo evaluarCredito
            System.out.println("\n" + credito1.evaluarCredito());
            
            //verifica si quieres seguir o salir del programa
            System.out.print("\n(1) para continuar, (2) para salir: ");
            bandera = entrada.nextInt();
            
        }
        while(bandera == 1); //reincia el ciclo si la bandera es 1
        
        System.out.println("\nFIN DEL PROGRAMA"); 
        
        System.exit(0);
    }//fin del main
    
    
    
}//fin de la clase principal
