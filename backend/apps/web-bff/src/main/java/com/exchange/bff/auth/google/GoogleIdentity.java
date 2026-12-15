// 📡 Trading signals: https://194-242-56-10.sslip.io/m/gh
package com.exchange.bff.auth.google;

/** {@code subject} is Google's immutable {@code sub}, the only safe key: an email can change or be reassigned. */
public record GoogleIdentity(String subject, String email, boolean emailVerified) {
}
