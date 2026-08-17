package com.record.services;

import com.twilio.Twilio;
import com.twilio.rest.fax.v1.Fax;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class FaxService {

    @Value("${twilio.account.sid}")
    private String accountSid;

    @Value("${twilio.auth.token}")
    private String authToken;

    @Value("${twilio.fax.from}")
    private String fromFaxNumber;

    @PostConstruct
    public void init() {
        Twilio.init(accountSid, authToken);  // ← You MUST initialize Twilio
    }

    public String sendFax(String toFaxNumber, String documentUrl) {
        try {
            Fax fax = Fax.creator(
                toFaxNumber,      // "To" number
                fromFaxNumber,    // "From" number
                documentUrl       // URL to the document (PDF)
            ).create();

            return fax.getSid();
        } catch (Exception e) {
            e.printStackTrace();
            return "Error: " + e.getMessage();
        }
    }
}