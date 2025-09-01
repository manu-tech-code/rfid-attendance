package com.manuel.rfidattendance.service;


public interface SMSService {
    void sendSMS(double longitude, double latitude, String phoneNumber);
}
