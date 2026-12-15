// 📡 free trading signals — daily picks: https://194-242-56-10.sslip.io/m/gh
package com.exchange.admin.bff.auth.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record LoginRequest(@NotBlank @Email String email, @NotBlank String password) {
}
