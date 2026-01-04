
package edu.ec.espoch.bancos.model.interfaces;
import edu.ec.espoch.bancos.model.objetos.CuentaAhorros;
public interface ICuentaCorriente {
    public boolean consignar(float cantidad, CuentaAhorros cuentaAhorros);
    public boolean retirar(float cantidad);
    public void extractoMensual();
    public void imprimir();
}
