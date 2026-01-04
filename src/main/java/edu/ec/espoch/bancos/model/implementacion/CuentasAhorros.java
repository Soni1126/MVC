
package edu.ec.espoch.bancos.model.implementacion;

import edu.ec.espoch.bancos.model.interfaces.ICuentaAhorros;
import edu.ec.espoch.bancos.model.objetos.CuentaAhorros;
public class CuentasAhorros extends Cuentas implements ICuentaAhorros {
    
    @Override
    public boolean consignar(float cantidad, CuentaAhorros cuentaAhorros) {
        //se puede consignar dinero si la cuenta está activa.
        //Debe invocar al método heredado.
        boolean resp=false;
       if (cuentaAhorros.isActiva()) {
            resp=super.consignar(cantidad, cuentaAhorros);      
        }
        return resp;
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
