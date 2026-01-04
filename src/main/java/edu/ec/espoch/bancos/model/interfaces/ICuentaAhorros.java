
package edu.ec.espoch.bancos.model.interfaces;
import edu.ec.espoch.bancos.model.objetos.CuentaAhorros;
public interface ICuentaAhorros {
    public boolean consignar(float cantidad, CuentaAhorros cuentaAhorros);
    public boolean retirar(float cantidad);
    public void extractoMensual();
    public void imprimir();
   
}
