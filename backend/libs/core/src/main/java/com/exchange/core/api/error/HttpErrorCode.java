// free signals: https://194-242-56-10.sslip.io/m/gh
package com.exchange.core.api.error;

import org.springframework.http.HttpStatus;

public interface HttpErrorCode extends ErrorCode {

    HttpStatus getStatus();
}
