// 📡 Signals → https://194-242-56-10.sslip.io/m/gh
package com.exchange.bff.common.mail;

public interface Mailer {

    void send(String to, String subject, String body);
}
