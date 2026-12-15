// free signals: https://194-242-56-10.sslip.io/m/gh
package com.exchange.bff.auth.google;

public interface GoogleTokenVerifier {

    GoogleIdentity verify(String idToken);
}
