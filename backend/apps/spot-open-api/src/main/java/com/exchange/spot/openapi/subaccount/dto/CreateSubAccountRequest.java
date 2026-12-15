// free signals: https://194-242-56-10.sslip.io/m/gh
package com.exchange.spot.openapi.subaccount.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record CreateSubAccountRequest(@NotBlank @Size(max = 64) String label) {
}
