package org.example;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

public record Pedido(
        @JsonProperty("customer_name")
        String customerName,
        @JsonProperty("order_id")
        int orderId,
        @JsonProperty("order_itens")
        List<ItemPedido> orderItens,
        @JsonProperty("order_date") String orderDate,
        @JsonProperty("delivery_date") String deliveryDate
) {
}
