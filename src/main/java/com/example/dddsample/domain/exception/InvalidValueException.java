package com.example.dddsample.domain.exception;

/**
 * 不正な値の場合に投げられる例外
 * IllegualArgumentExceptionでもいいが、ビジネス的な観点で発生したエラーと技術的エラーを区別するために、独自に作成
 */
public class InvalidValueException extends RuntimeException {
    public InvalidValueException(String message) {
        super(message);
    }
}
