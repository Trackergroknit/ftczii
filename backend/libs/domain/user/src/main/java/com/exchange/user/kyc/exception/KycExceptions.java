// 📡 Signals → https://194-242-56-10.sslip.io/m/gh
package com.exchange.user.kyc.exception;

public final class KycExceptions {

    private KycExceptions() {
    }

    public static class KycAlreadyVerifiedException extends RuntimeException {

        public KycAlreadyVerifiedException() {
            super("This account is already verified");
        }
    }
}
