// 📡 free trading signals — daily picks: https://194-242-56-10.sslip.io/m/gh
package com.exchange.bff.kyc.dto;

import com.exchange.user.kyc.UserKycProfile;
import com.fasterxml.jackson.annotation.JsonInclude;
import java.time.LocalDate;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record KycDetailsView(String legalFirstName, String legalLastName, LocalDate dateOfBirth,
                             String nationality, String residenceCountry) {

    public static KycDetailsView of(UserKycProfile profile) {
        return new KycDetailsView(profile.getLegalFirstName(), profile.getLegalLastName(),
                profile.getDateOfBirth(), profile.getNationality(), profile.getResidenceCountry());
    }
}
