package tech.heitororlando.MiniERP.Enums;

public enum OrderStatusEnum {
    PENDING("Pendente"),
    CONFIRMED("Separando"),
    SHIPPED("Enviado"),
    DELIVERED("Entregue");

    private final String label;

    OrderStatusEnum(String label) {
        this.label = label;
    }

    public String getLabel() {
        return label;
    }
}
