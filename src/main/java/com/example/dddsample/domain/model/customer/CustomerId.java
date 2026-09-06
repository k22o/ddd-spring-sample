package com.example.dddsample.domain.model.customer;

import com.example.dddsample.domain.exception.InvalidValueException;
import org.jspecify.annotations.NullMarked;

/**
 * 顧客IDを表す値オブジェクト。
 *
 * @param value UUID形式の顧客ID
 */
@NullMarked
public record CustomerId(String value) {

    public CustomerId {
        if (value.isBlank()) {
            throw new InvalidValueException("顧客IDは必須です");
        }
    }
}
