package com.manuel.rfidattendance.controller;

import com.manuel.rfidattendance.dto.RfidDTO;
import com.manuel.rfidattendance.entity.Rfid;
import com.manuel.rfidattendance.response.RfidResponse;
import com.manuel.rfidattendance.service.RfidService;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/rfid")
@RequiredArgsConstructor
public class RfidController {
    private final RfidService rfidService;

    @GetMapping()
    public ResponseEntity<List<RfidResponse>> getRfidList() {
        return ResponseEntity.ok(rfidService.getRfidList());
    }

    @GetMapping("/{rfidId}")
    public ResponseEntity<Rfid> getRfidById(@PathVariable Long rfidId) {
        return ResponseEntity.ok(rfidService.getRfidById(rfidId));
    }

    @PostMapping("/add")
    public ResponseEntity<String> addRfid(@RequestBody List<RfidDTO> rfidDto) {
        return ResponseEntity.ok(rfidService.addRfid(rfidDto));
    }

    @PatchMapping("/{rfidId}")
    public ResponseEntity<String> updateRfid(@PathVariable Long rfidId, @RequestBody RfidDTO rfidDto) {
        return ResponseEntity.ok(rfidService.updateRfid(rfidId, rfidDto));
    }

    @DeleteMapping("/{rfidId}")
    public ResponseEntity<String> deleteRfid(@PathVariable Long rfidId) {
        return ResponseEntity.ok(rfidService.deleteRfid(rfidId));
    }

    @GetMapping("/unassigned")
    public ResponseEntity<List<RfidResponse>> getUnassignedRfids() {
        return ResponseEntity.ok(rfidService.getUnassignedRfids());
    }

    @GetMapping("/verify/{rfid}")
    public ResponseEntity<Boolean> verifyRfid(@PathVariable String rfid) {
        return ResponseEntity.ok(rfidService.isRFIDRegistered(rfid));
    }
}
