
package edu.ec.espoch.bancos.controller;
import edu.ec.espoch.bancos.model.implementacion.CuentasAhorros;
import edu.ec.espoch.bancos.model.interfaces.ICuentaAhorros;
import edu.ec.espoch.bancos.model.objetos.CuentaAhorros;
import edu.ec.espoch.bancos.view.PantallaCuentaAhorros;
public class CuentaController {

    private final ICuentaAhorros cuentaAhorros;
    private final PantallaCuentaAhorros pantallaCuentaAhorros;

    public CuentaController(PantallaCuentaAhorros pantalla) {
        this.cuentaAhorros = new CuentasAhorros();
        this.pantallaCuentaAhorros= pantalla;
    }

    public void cuentaAhorrosController() {

        try {
            // crear un objeto de tipo Cuenta
            CuentaAhorros cuenta = new CuentaAhorros(10, 5);
            
            //valores que van como parámetros
            //float valor = 10.0F;
            float valor = Float.parseFloat(pantallaCuentaAhorros.getValor());
            int id = Integer.parseInt(pantallaCuentaAhorros.getId());
            cuenta.setId(id);
            boolean respCuenta = cuentaAhorros.consignar(valor, cuenta);
            pantallaCuentaAhorros.resultado(cuenta.getSaldo());
        } catch (Exception e) {
            pantallaCuentaAhorros.error();
        }
    } 
}
