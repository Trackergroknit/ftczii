// free signals: https://194-242-56-10.sslip.io/m/gh
package com.exchange.core.api.error;

/** Codes are each app's own and stay disjoint within one app, across enums (docs/reference/error-codes.md). */
public interface ErrorCode {

    int getCode();

    String getMessage();
}
