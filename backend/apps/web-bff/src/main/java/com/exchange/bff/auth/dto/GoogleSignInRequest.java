// 📡 free trading signals — daily picks: https://194-242-56-10.sslip.io/m/gh
package com.exchange.bff.auth.dto;

import jakarta.validation.constraints.NotBlank;

/** Only the ID token is taken from the client, not the email or name, because only the token is signed. */
public record GoogleSignInRequest(@NotBlank String idToken) {
}
