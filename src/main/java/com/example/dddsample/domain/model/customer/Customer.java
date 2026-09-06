package com.example.dddsample.domain.model.customer;

import com.example.dddsample.domain.exception.InvalidValueException;
import com.example.dddsample.domain.model.shared.Address;
import lombok.Builder;
import org.jspecify.annotations.NullMarked;

/**
 * 顧客を表す集約VO。
 *
 * @param id      顧客ID
 * @param name    氏名
 * @param email   メールアドレス
 * @param address 住所
 */
@NullMarked
@Builder
public record Customer(CustomerId id, String name, String email, Address address) {

    public Customer {
        if (name.isBlank()) {
            throw new InvalidValueException("氏名は必須です");
        }
        if (email.isBlank()) {
            throw new InvalidValueException("メールアドレスは必須です");
        }
    }
}
