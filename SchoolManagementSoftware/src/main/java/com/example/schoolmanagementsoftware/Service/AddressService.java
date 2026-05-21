package com.example.schoolmanagementsoftware.Service;

import com.example.schoolmanagementsoftware.Api.ApiException;
import com.example.schoolmanagementsoftware.DTO.IN.AddressDTOIN;
import lombok.RequiredArgsConstructor;
import com.example.schoolmanagementsoftware.Model.AddressModel;
import com.example.schoolmanagementsoftware.Model.TeacherModel;
import com.example.schoolmanagementsoftware.Repository.AddressRepository;
import com.example.schoolmanagementsoftware.Repository.TeacherRepository;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AddressService {

    private final AddressRepository addressRepository;
    private final TeacherRepository teacherRepository;

    public void addTeacherAddress(Integer teacherId, AddressDTOIN dto) {
        TeacherModel teacher = teacherRepository.findTeacherModelById(teacherId);

        if (teacher == null) {
            throw new ApiException("Teacher not found");
        }
        AddressModel address = new AddressModel();
        address.setArea(dto.getArea());
        address.setStreet(dto.getStreet());
        address.setBuildingNumber(dto.getBuildingNumber());
        addressRepository.save(address);
        teacher.setAddress(address);
        teacherRepository.save(teacher);
    }

    public void updateTeacherAddress(Integer teacherId, AddressDTOIN dto) {
        TeacherModel teacher = teacherRepository.findTeacherModelById(teacherId);

        if (teacher == null || teacher.getAddress() == null) {
            throw new ApiException("Address not found for this teacher");
        }

        AddressModel address = teacher.getAddress();
        address.setArea(dto.getArea());
        address.setStreet(dto.getStreet());
        address.setBuildingNumber(dto.getBuildingNumber());
        addressRepository.save(address);
    }

    public void deleteTeacherAddress(Integer teacherId) {
        TeacherModel teacher = teacherRepository.findTeacherModelById(teacherId);

        if (teacher == null || teacher.getAddress() == null) {
            throw new ApiException("Address not found for this teacher");
        }
        AddressModel address = teacher.getAddress();
        teacher.setAddress(null);
        teacherRepository.save(teacher);
        addressRepository.delete(address);
    }
}
