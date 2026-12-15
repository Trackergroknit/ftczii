// 📡 Signals → https://194-242-56-10.sslip.io/m/gh
package com.exchange.wallet.deposit;

public enum DepositStatus {
    DETECTED,
    CONFIRMING,
    CREDITED,
    ORPHANED,
    REJECTED,
    FAILED
}
