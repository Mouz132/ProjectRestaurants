package ma.emsi.restaurantservice.entities;

import lombok.Getter;

@Getter
public enum PriceRange {
    BUDGET("€"),
    MODERATE("€€"),
    EXPENSIVE("€€€"),
    LUXURY("€€€€");

    private final String symbol;

    PriceRange(String symbol) {
        this.symbol = symbol;
    }
}
