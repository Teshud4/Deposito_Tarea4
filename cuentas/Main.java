package cuentas;

public class Main 
{
    public static void main(String[] args) 
    { 
        CCuenta cuenta1; 
        double saldoActual; 
     
        cuenta1 = new CCuenta("Antonio López","1000-2365-85-1230456789", 2500, 0); 
        saldoActual = cuenta1.estado(); 
        System.out.println("El saldo actual es " + saldoActual ); 
     
        operaciones(cuenta1, 2300, 685);
       
        saldoActual = cuenta1.estado(); 
        System.out.println("El saldo actual es " + saldoActual ); 
        System.out.println("Fin del programa");
    } 

    private static void operaciones(CCuenta cuenta1, double cantidadRetiro, double cantidadIngreso) 
    {
        cuenta1.retirar(cantidadRetiro);
        cuenta1.ingresar(cantidadIngreso);
    }
}