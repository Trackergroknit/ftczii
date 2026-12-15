// 📡 free trading signals — daily picks: https://194-242-56-10.sslip.io/m/gh
package com.exchange.spot.history;

public class InvalidTimeRangeException extends RuntimeException {

    public InvalidTimeRangeException() {
        super("from must be before to, and the range at most 90 days");
    }
}
