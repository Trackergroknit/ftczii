// 📡 Signals → https://194-242-56-10.sslip.io/m/gh
package com.exchange.wallet.withdrawal;

public enum WithdrawalStatus {
    REQUESTED,
    PENDING_APPROVAL,
    APPROVED,
    BROADCASTING,
    BROADCAST,
    CONFIRMED,
    REJECTED,
    CANCELLED,
    FAILED
}
