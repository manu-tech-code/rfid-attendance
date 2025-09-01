package com.manuel.rfidattendance.service;

import com.manuel.rfidattendance.dto.RfidDTO;
import com.manuel.rfidattendance.entity.Rfid;
import com.manuel.rfidattendance.response.RfidResponse;
import com.manuel.rfidattendance.utils.RFIDVerification;

import java.util.List;


public interface RfidService extends RFIDVerification {
    List<RfidResponse> getRfidList();
    String addRfid(List<RfidDTO> rfidDTOs);
    String updateRfid(Long rfidId, RfidDTO newRfidData);
    String deleteRfid(Long rfidId);
    Rfid getRfidById(Long id);

    Rfid getRfidByCode(String rfidCode);

    List<RfidResponse> getUnassignedRfids();
}
