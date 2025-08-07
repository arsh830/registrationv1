package com.api1.service;

import com.api1.entity.Registration;
import com.api1.payload.RegistrationDto;
import com.api1.repository.RegistrationRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class RegistrationService {
    // here is no use of @Autowired / constructor based dependency injection used.
    private RegistrationRepository registrationRepository;
    private ModelMapper modelMapper;

    public RegistrationService(RegistrationRepository registrationRepository) {
        this.registrationRepository = registrationRepository;
        this.modelMapper= modelMapper;
    }
    public List<RegistrationDto> getRegistrations() {
        List<Registration> registrations= registrationRepository.findAll();
        List<RegistrationDto> dtos = registrations.stream().map(r -> mapToDto(r)).collect(Collectors.toList());
        return dtos;
    }


    public RegistrationDto createRegistration(RegistrationDto registrationDto) {
        Registration registration = new Registration();

        registration.setName(registrationDto.getName());
        registration.setEmail(registrationDto.getEmail());
        registration.setMobile(registrationDto.getMobile());

        Registration savedEntity = registrationRepository.save(registration);

        RegistrationDto dto = new RegistrationDto();
        dto.setName(savedEntity.getName());
        dto.setEmail(savedEntity.getEmail());
        dto.setMobile(savedEntity.getMobile());
        return dto;


    }
    public void deleteRegistration(long id) {
        registrationRepository.deleteById(id);
    }

    public Registration updateRegistration(long id, Registration registration) {
        Registration r = registrationRepository.findById(id).get();
        r.setName(registration.getName());
        r.setEmail(registration.getEmail());
        r.setMobile(registration.getMobile());
        Registration savedEntity = registrationRepository.save(r);
        return savedEntity;
    }


    public List<RegistrationDto> getRegistrationsDto() {
        return null;
    }
}

