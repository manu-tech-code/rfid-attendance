package com.manuel.rfidattendance.service.impl;

import com.manuel.rfidattendance.dto.RfidDTO;
import com.manuel.rfidattendance.entity.Rfid;
import com.manuel.rfidattendance.repository.RfidRepository;
import com.manuel.rfidattendance.response.RfidResponse;
import com.manuel.rfidattendance.service.RfidService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class RfidServiceImpl implements RfidService {
    private final RfidRepository rfidRepository;

    @Override
    public List<RfidResponse> getRfidList() {
        List<Rfid> all = rfidRepository.findAll();

        return all.stream()
                .map(rfid -> RfidResponse
                        .builder()
                        .id(rfid.getId())
                        .code(rfid.getCode())
                        .studentName(rfid.getStudent() != null ? rfid.getStudent().getFirstName() + " " + rfid.getStudent().getLastName() : null)
                        .build())
                .toList();
    }

    @Override
    public String addRfid(List<RfidDTO> rfidDTOs) {
        StringBuilder response = new StringBuilder();
        for (RfidDTO rfidDTO : rfidDTOs) {
            Rfid rfid = new Rfid();
            rfid.setCode(rfidDTO.code());
            rfidRepository.save(rfid);
            response.append("RFID with ID ").append(rfid.getId()).append(" added successfully.\n");
        }
        return response.toString();
    }


    @Override
    public String updateRfid(Long rfidId, RfidDTO newRfidData) {
        Rfid rfid = getRfid(rfidId);
        rfid.setCode(newRfidData.code());
        rfidRepository.save(rfid);
        return "RFID with ID " + rfidId + " updated successfully";
    }

    @Override
    public String deleteRfid(Long rfidId) {
        Rfid rfid = getRfid(rfidId);
        rfidRepository.delete(rfid);
        return "RFID with ID " + rfidId + " deleted successfully";
    }

    @Override
    public Rfid getRfidById(Long id) {
        return getRfid(id);
    }

    @Override
    public Rfid getRfidByCode(String rfidCode) {
        return rfidRepository.findByCode(rfidCode).orElse(null);
    }

    @Override
    public List<RfidResponse> getUnassignedRfids() {
        return rfidRepository.findAllByStudentIsNull().stream().map(
                rfid -> RfidResponse.builder()
                        .id(rfid.getId())
                        .code(rfid.getCode())
                        .studentName(null)
                        .build()).toList();
    }

    private Rfid getRfid(Long rfidId) {
        return rfidRepository.findById(rfidId)
                .orElse(null);
    }

    @Override
    public boolean isRFIDRegistered(String rfid) {
        return rfidRepository.findByCode(rfid).isPresent();
    }
}
