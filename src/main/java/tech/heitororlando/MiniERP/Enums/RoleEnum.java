package tech.heitororlando.MiniERP.Enums;

public enum RoleEnum {
    SELLER("Vendedor"),
    STOCKER("Estoquista"),
    ADMIN("Administrador");

    private final String label;

    RoleEnum(String label) {
        this.label = label;
    }

    public String getLabel() {
        return label;
    }
}
