package com.example.dddsample.domain.model.product;

import com.example.dddsample.domain.exception.InvalidValueException;
import org.jspecify.annotations.NullMarked;

/**
 * 商品IDを表す値オブジェクト。
 *
 * @param value UUID形式の商品ID
 */
@NullMarked
public record ProductId(String value) {

    public ProductId {
        if (value.isBlank()) {
            throw new InvalidValueException("商品IDは必須です");
        }
    }
}
