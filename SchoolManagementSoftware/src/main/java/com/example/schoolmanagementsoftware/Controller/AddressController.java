package com.example.schoolmanagementsoftware.Controller;

import com.example.schoolmanagementsoftware.Api.ApiResponse;
import com.example.schoolmanagementsoftware.DTO.IN.AddressDTOIN;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import com.example.schoolmanagementsoftware.Service.AddressService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/address")
public class AddressController {

    private final AddressService addressService;

    @PostMapping("/add/{teacherId}")
    public ResponseEntity<?> addTeacherAddress(@PathVariable Integer teacherId, @RequestBody @Valid AddressDTOIN address) {
        addressService.addTeacherAddress(teacherId, address);
        return ResponseEntity.status(200).body(new ApiResponse("Teacher address added successfully"));
    }

    @PutMapping("/update/{teacherId}")
    public ResponseEntity<?> updateTeacherAddress(@PathVariable Integer teacherId, @RequestBody @Valid AddressDTOIN address) {
        addressService.updateTeacherAddress(teacherId, address);
        return ResponseEntity.status(200).body(new ApiResponse("Teacher address updated successfully"));
    }

    @DeleteMapping("/delete/{teacherId}")
    public ResponseEntity<?> deleteTeacherAddress(@PathVariable Integer teacherId) {
        addressService.deleteTeacherAddress(teacherId);
        return ResponseEntity.status(200).body(new ApiResponse("Teacher address deleted successfully"));
    }
}
