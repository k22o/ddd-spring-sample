package com.example.dddsample.domain.model.shared;

import com.example.dddsample.domain.exception.InvalidValueException;
import org.jspecify.annotations.NullMarked;

/**
 * 住所を表す値オブジェクト。
 *
 * @param postalCode 郵便番号
 * @param prefecture 都道府県
 * @param city       市区町村
 * @param street     番地・建物名
 */
@NullMarked
public record Address(String postalCode, String prefecture, String city, String street) {

    public Address {
        if (postalCode.isBlank()) {
            throw new InvalidValueException("郵便番号は必須です");
        }
        if (prefecture.isBlank()) {
            throw new InvalidValueException("都道府県は必須です");
        }
        if (city.isBlank()) {
            throw new InvalidValueException("市区町村は必須です");
        }
        if (street.isBlank()) {
            throw new InvalidValueException("番地・建物名は必須です");
        }
    }
}
