package com.manuel.rfidattendance.utils;

public interface RFIDVerification {

    /**
     * Checks if the RFID is already registered.
     *
     * @param rfid the RFID to check
     * @return true if the RFID is already registered, false otherwise
     */
    boolean isRFIDRegistered(String rfid);
}
