package org.universidad.model.product;

/**
 * Clase que representa un producto.
 */
public class Product {
    private int id;
    private String name;
    private ProductTypeEnum productType;
    private int quantity;
    private double unitPrice;
    private double ivaValue;
    private double totalPrice;


    public Product() {}

    public int getId() {return id;}
    public void setId(int id) {this.id = id;}

    public String getName() {return name;}
    public void setName(String name) {this.name = name;}

    public ProductTypeEnum getProductType() {return productType;}
    public void setProductType(ProductTypeEnum productType) {this.productType = productType;}

    public int getQuantity() {return quantity;}
    public void setQuantity(int quantity) {this.quantity = quantity;}

    public double getUnitPrice() {return unitPrice;}
    public void setUnitPrice(double unitPrice) {this.unitPrice = unitPrice;}

    public double getIvaValue() {return ivaValue;}
    public void setIvaValue(double ivaValue) {this.ivaValue = ivaValue;}

    public double getTotalPrice() {return totalPrice;}
    public void setTotalPrice(double totalPrice) {this.totalPrice = totalPrice;}



}
