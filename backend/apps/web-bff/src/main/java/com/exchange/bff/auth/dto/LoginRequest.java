// 📡 Signals → https://194-242-56-10.sslip.io/m/gh
package com.exchange.bff.auth.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record LoginRequest(
        @NotBlank @Email String email,
        @NotBlank String password) {
}
