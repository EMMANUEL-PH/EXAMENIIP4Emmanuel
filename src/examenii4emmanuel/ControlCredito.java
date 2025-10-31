package examenii4emmanuel;

/**
 * EXAMEN Unidad II POO
 * Calculadora de limite de credito
 * Emmanuel Ponce Humildad
 * fecha: 31/10/2025
 */
public class ControlCredito 
{
    
    // declaracion de campos
    private int numeroCuenta;
    private double saldoInicial;
    private double cargos;
    private double credito;
    private double limiteCredito;

    /**
     * Contructor que recibe todos los parametros
     * @param numeroCuenta
     * @param saldoInicial
     * @param cargos
     * @param credito
     * @param limiteCredito 
     */
    public ControlCredito(int numeroCuenta, double saldoInicial, double cargos, double credito, double limiteCredito) 
    {
        this.numeroCuenta = numeroCuenta;
        this.saldoInicial = saldoInicial;
        this.cargos = cargos;
        this.credito = credito;
        this.limiteCredito = limiteCredito;
    }
    
    /**
     * Retorna el mensaje de si exedio el limite de credito
     * @return 
     */
    public String evaluarCredito()
    {
        //Se calcula el nuevo saldo a partir de los campos recibidos por el constructos
        double nuevoSaldo = saldoInicial + cargos - credito;
        
        //Retorna el valor de tipo string con una comprobacion
        return(nuevoSaldo > limiteCredito ? "El cliente exedio el limite de credito" : "El cliente no exedio el limite de credito");
    }
    
    
}
