//package com.manuel.rfidattendance.controller;
//
//import com.manuel.rfidattendance.service.AdminService;
//import lombok.RequiredArgsConstructor;
//import org.springframework.web.bind.annotation.GetMapping;
//import org.springframework.web.bind.annotation.PostMapping;
//import org.springframework.web.bind.annotation.RequestMapping;
//import org.springframework.web.bind.annotation.RestController;
//
//@RestController
//@RequestMapping("/api")
//@RequiredArgsConstructor
//public class AdminController {
//    private final AdminService adminService;
//
//    @PostMapping("/add-rfid")
//    public String addRfid() {
//        return "RFID added successfully!";
////        return adminService.addRfid();
//    }
//
//    @PostMapping("/rfid")
//    public String handleRfid() {
//        // Logic to handle RFID data would go here
//        return "RFID data received successfully!";
//    }
//}
