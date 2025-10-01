//package com.cicl.travelcare.controller;
//
//import com.cicl.travelcare.dto.response.DetailsResponse;
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.*;
//
//import java.util.List;
//
//@RestController
//@RequestMapping("/insurances")
//public class InsurancesController {
//
//    @GetMapping("{vehicle_number}")
//    public ResponseEntity<List<DetailsResponse>> insurances(@PathVariable("vehicle_number") String vehicleNumber) {
//        System.out.println(vehicleNumber);
//        List<DetailsResponse> detailResponse = null;// = DetailsResponse.getOne(id);
//        if (detailResponse == null) {
//            return ResponseEntity.notFound().build();
//        }
//        return ResponseEntity.ok(detailResponse);
//    }
//
//}
