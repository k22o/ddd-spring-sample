package com.example.dddsample.domain.model.order;

import com.example.dddsample.domain.exception.InvalidValueException;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

/**
 * {@link OrderId} の単体テスト。
 */
@SuppressWarnings({"NonAsciiCharacters"})
class OrderIdTest {

    @Nested
    class Constructor {

        @Test
        void 値が空の場合はExceptionをスローする() {
            assertThatThrownBy(() -> new OrderId(" ")).isInstanceOf(InvalidValueException.class);
        }

        @Test
        void 値が入力されていれば生成できる() {
            final OrderId orderId = new OrderId("order-1");

            assertThat(orderId.value()).isEqualTo("order-1");
        }
    }
}
