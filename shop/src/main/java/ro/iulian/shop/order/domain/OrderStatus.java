package ro.iulian.shop.order.domain;

public enum OrderStatus {

    DELIVERED("Livrată", "badge--status-delivered"),
    PROCESSING("În curs de procesare", "badge--status-processing"),
    CANCELLED("Anulată", "badge--status-cancelled");

    private final String displayName;
    private final String cssClass;

    OrderStatus(String displayName, String cssClass) {
        this.displayName = displayName;
        this.cssClass = cssClass;
    }

    public String getDisplayName() {
        return displayName;
    }

    public String getCssClass() {
        return cssClass;
    }
}
