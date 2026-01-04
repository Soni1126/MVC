
package edu.ec.espoch.bancos.model.objetos;
public class CuentaCorriente extends Cuenta{
    private float sobregiro=0;
    public CuentaCorriente(float saldo, float tasaAnual) {
        super(saldo, tasaAnual);
    }

    public float getSobregiro() {
        return sobregiro;
    }

    public void setSobregiro(float sobregiro) {
        this.sobregiro = sobregiro;
    }
    
    
    
}
