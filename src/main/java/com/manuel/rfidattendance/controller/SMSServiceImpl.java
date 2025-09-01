package com.manuel.rfidattendance.controller;
import Zenoph.Notify.Enums.AuthModel;
import Zenoph.Notify.Enums.SMSType;
import Zenoph.Notify.Request.SMSRequest;
import Zenoph.Notify.Response.APIResponse;
import com.manuel.rfidattendance.service.SMSService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class SMSServiceImpl implements SMSService {

    @Value("${sms.api-key}")
    private String apiKey;

    @Value("${sms.sender}")
    private String sender;

    public void sendSMS(double longitude, double latitude, String phoneNumber) {
        try {
            SMSRequest smsRequest = getSmsRequest(longitude, latitude);

            smsRequest.addDestination("233"+phoneNumber.substring(1)); // Ghana country code +233

            APIResponse response = smsRequest.submit();
            System.out.println("SMS sent. Status: " + response.getHttpStatusCode());
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    private SMSRequest getSmsRequest(double longitude, double latitude) throws Exception {
        SMSRequest smsRequest = new SMSRequest();
        smsRequest.setHost("api.smsonlinegh.com");
        smsRequest.setAuthModel(AuthModel.API_KEY);
        smsRequest.setAuthApiKey(apiKey);

        String liveLocationUrl = "https://www.google.com/maps?q=" + latitude + "," + longitude;

        String message = "Hello! your ward is currently at: " + liveLocationUrl;

        smsRequest.setMessage(message);
        smsRequest.setSender(sender);
        smsRequest.setSMSType(SMSType.GSM_DEFAULT);
        return smsRequest;
    }
}
