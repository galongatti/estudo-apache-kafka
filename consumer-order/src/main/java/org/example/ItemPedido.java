package org.example;

import com.fasterxml.jackson.annotation.JsonProperty;

public record ItemPedido(
        @JsonProperty("id_item") int idItem,
        @JsonProperty("product_name") String productName,
        double value,
        int quantity,
        String category
) {
}