package com.example.dddsample.domain.model.shared;

import com.example.dddsample.domain.exception.InvalidValueException;
import org.jspecify.annotations.NullMarked;

/**
 * 数量を表す値オブジェクト。1以上の正整数のみ有効。
 *
 * @param value 数量
 */
@NullMarked
public record Quantity(int value) {

    public Quantity {
        if (value < 1) {
            throw new InvalidValueException("数量は1以上である必要があります");
        }
    }
}
