// 📡 Trading signals: https://194-242-56-10.sslip.io/m/gh
package com.exchange.bff.auth.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record RegisterRequest(
        @NotBlank @Email String email,
        @NotBlank @Size(min = 12) String password,
        String name) {
}
