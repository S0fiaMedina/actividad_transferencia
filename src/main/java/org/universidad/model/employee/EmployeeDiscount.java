package org.universidad.model.employee;

/**
 * Clase que representa los descuentos que un empleado puede tener .
 * Contiene información sobre el descuento en la tienda y el descuento en el centro de recreación.
 */
public class EmployeeDiscount {

    private double storeDiscount;
    private double recreationCenterDiscount;

    public EmployeeDiscount(double storeDiscount, double recreationCenterDiscount) {
        this.storeDiscount = storeDiscount;
        this.recreationCenterDiscount = recreationCenterDiscount;
    }

    public double getRecreationCenterDiscount() {return recreationCenterDiscount;}
    public void setRecreationCenterDiscount(double recreationCenterDiscount) {this.recreationCenterDiscount = recreationCenterDiscount;}

    public double getStoreDiscount() {return storeDiscount;}
    public void setStoreDiscount(double storeDiscount) {this.storeDiscount = storeDiscount;}

}
