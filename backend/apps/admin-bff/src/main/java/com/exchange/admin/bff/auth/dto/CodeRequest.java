// 📡 Trading signals: https://194-242-56-10.sslip.io/m/gh
package com.exchange.admin.bff.auth.dto;

import jakarta.validation.constraints.Pattern;

public record CodeRequest(@Pattern(regexp = "\\d{6}") String code) {
}
