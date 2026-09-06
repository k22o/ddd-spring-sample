package com.example.dddsample.domain.model.order;

import com.example.dddsample.domain.exception.InvalidValueException;
import org.jspecify.annotations.NullMarked;

/**
 * 注文明細IDを表す値オブジェクト。
 *
 * @param value UUID形式の注文明細ID
 */
@NullMarked
public record OrderItemId(String value) {

    public OrderItemId {
        if (value.isBlank()) {
            throw new InvalidValueException("注文明細IDは必須です");
        }
    }
}
