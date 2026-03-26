package org.universidad.model.product;

/**
 * Enum que representa los tipos de productos disponibles en la universidad.
 * Cada tipo de producto tiene un nombre para mostrar.
 */
public enum ProductTypeEnum {

    CLEANING_SUPPLIES("ASEO", 0.19),
    STATIONERY("PAPELERÍA", 0.09),
    GROCERIES("VÍVERES", 0.15),
    PET_PRODUCTS("PRODUCTOS PARA MASCOTAS", 0.16),
    OTHER("OTROS", 0.1);

    private final String displayName;
    private final double taxDiscount;


    /**
     * Metodo estático que convierte una cadena de texto en un valor del enum ProductTypeEnum.
     * @param displayName La cadena de texto que representa el tipo de producto
     * @return El valor correspondiente del enum ProductTypeEnum.
     */
    public static ProductTypeEnum fromDisplayName(String displayName) {
        for (ProductTypeEnum type : ProductTypeEnum.values()) {
            if (type.displayName.equalsIgnoreCase(displayName)) {
                return type;
            }
        }
        throw new IllegalArgumentException("Tipo de producto no válido: " + displayName);
    }

    ProductTypeEnum(String displayName, double taxDiscount) {
        this.displayName = displayName;
        this.taxDiscount = taxDiscount;
    }

    public String getDisplayName() {return displayName;}
    public double getTaxDiscount() {return taxDiscount;}


}
