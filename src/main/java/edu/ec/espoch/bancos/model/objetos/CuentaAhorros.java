
package edu.ec.espoch.bancos.model.objetos;
public class CuentaAhorros extends Cuenta{
   
    private boolean activa;
    
    public CuentaAhorros(float saldo, float tasaAnual) {
        super(saldo, tasaAnual);
        this.activa = true;
    }
    public boolean isActiva(){
        return activa;
    }

    public void setActiva(boolean activa) {
        this.activa = activa;
    }
}
