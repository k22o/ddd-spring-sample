package com.example.dddsample.domain.model.customer;

import com.example.dddsample.domain.exception.InvalidValueException;
import com.example.dddsample.domain.model.shared.Address;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

/**
 * {@link Customer} の単体テスト。
 */
@SuppressWarnings({"NonAsciiCharacters"})
class CustomerTest {

    private static final Address ADDRESS = new Address("100-0001", "東京都", "千代田区", "1-1-1");

    @Nested
    class Constructor {

        // builderを使ったテストを試しに書いてみる
        @Test
        void 氏名が空の場合はExceptionをスローする() {
            final Customer.CustomerBuilder customerBUilder = Customer.builder()
                    .id(new CustomerId("customer-1"))
                    .name(" ")
                    .email("test@example.com")
                    .address(ADDRESS);
            assertThatThrownBy(customerBUilder::build).isInstanceOf(InvalidValueException.class);
        }

        @Test
        void メールアドレスが空の場合はExceptionをスローする() {
            assertThatThrownBy(() -> new Customer(new CustomerId("customer-1"), "山田太郎", " ", ADDRESS))
                    .isInstanceOf(InvalidValueException.class);
        }

        @Test
        void 氏名とメールアドレスが入力されていれば生成できる() {
            final Customer customer = new Customer(new CustomerId("customer-1"), "山田太郎", "test@example.com", ADDRESS);

            assertThat(customer.name()).isEqualTo("山田太郎");
        }
    }
}
