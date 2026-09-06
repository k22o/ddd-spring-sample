package com.example.dddsample.domain.model.order;

import com.example.dddsample.domain.exception.InvalidValueException;
import org.jspecify.annotations.NullMarked;

/**
 * 注文IDを表す値オブジェクト。
 *
 * @param value UUID形式の注文ID
 */
@NullMarked
public record OrderId(String value) {

    public OrderId {
        if (value.isBlank()) {
            throw new InvalidValueException("注文IDは必須です");
        }
    }
}
