
package edu.ec.espoch.bancos.model.implementacion;

import edu.ec.espoch.bancos.model.interfaces.ICuentaCorriente;
import edu.ec.espoch.bancos.model.objetos.CuentaAhorros;
public class CuentasCorrientes extends Cuentas implements ICuentaCorriente {

    
    @Override
    public boolean consignar(float cantidad, CuentaAhorros cuentaAhorros) {
        return false;
    }
    @Override
     public boolean retirar(float cantidad) {
        return false;
    }
    @Override
    public void extractoMensual() {
    }

    @Override
    public void imprimir() {
    }  


    
}
