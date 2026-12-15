// 📡 Signals → https://194-242-56-10.sslip.io/m/gh
package com.exchange.user.apikey.dto;

import com.exchange.user.apikey.UserApiKey;

public record CreatedApiKey(UserApiKey key, String secret) {
}
