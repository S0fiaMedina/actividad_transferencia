package org.universidad.model.product;

/**
 * Clase que representa un producto.
 */
public class Product {
    private String name;
    private ProductTypeEnum productType;
    private int quantity;
    private double unitPrice;
    private double totalPrice;


    public Product() {}


    public String getName() {return name;}
    public void setName(String name) {this.name = name;}

    public ProductTypeEnum getProductType() {return productType;}
    public void setProductType(ProductTypeEnum productType) {this.productType = productType;}

    public int getQuantity() {return quantity;}
    public void setQuantity(int quantity) {this.quantity = quantity;}

    public double getUnitPrice() {return unitPrice;}
    public void setUnitPrice(double unitPrice) {this.unitPrice = unitPrice;}

    public double getTotalPrice() {return totalPrice;}
    public void setTotalPrice(double totalPrice) {this.totalPrice = totalPrice;}



}
