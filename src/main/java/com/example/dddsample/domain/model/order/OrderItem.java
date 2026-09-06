package com.example.dddsample.domain.model.order;

import com.example.dddsample.domain.exception.InvalidValueException;
import com.example.dddsample.domain.model.product.ProductId;
import com.example.dddsample.domain.model.shared.Money;
import com.example.dddsample.domain.model.shared.Quantity;
import lombok.Getter;
import org.jspecify.annotations.NullMarked;

/**
 * 注文明細を表す、{@link Order} 集約内のEntity。
 * record型に変換できるけど、今後の拡張を考えて、entityはclassで実装する。
 */
@NullMarked
@Getter
public class OrderItem {

    final OrderItemId id;
    final ProductId productId;
    final String productName;
    final Money unitPrice;
    final Quantity quantity;

    public OrderItem(OrderItemId id, ProductId productId, String productName, Money unitPrice, Quantity quantity) {
        if (productName.isBlank()) {
            throw new InvalidValueException("商品名は必須です");
        }

        this.id = id;
        this.productId = productId;
        this.productName = productName;
        this.unitPrice = unitPrice;
        this.quantity = quantity;
    }

    /**
     * 小計金額（単価 × 数量）を算出する。
     *
     * @return 小計金額
     */
    public Money subtotal() {
        return unitPrice.multiply(quantity.value());
    }
}
