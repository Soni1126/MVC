
package edu.ec.espoch.bancos.view;

import edu.ec.espoch.bancos.controller.CuentaController;
public class PantallaCuentaAhorros {
    
    private final CuentaController controlador;

    public PantallaCuentaAhorros() {
        this.controlador= new CuentaController(this);
    }
    
    public void btnEnviar(){    
        controlador.cuentaAhorrosController();
    }
    
    
    public String getId() {
        return "1";
    }

    public String getValor() {
        return "Sonia";
    }
    
    public void error(){
        System.out.println("Error, llame al administrador del sistema...");
    }
    
    public void resultado(float saldoActual){
    
        System.out.println("Saldo actual:"+saldoActual);
    
    }
}
