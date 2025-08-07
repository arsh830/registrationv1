import com.api1.payload.RegistrationDto;
import  org.hibernate.annotations.CompositeTypeRegistrations;
import org.springframework.http.HttpStatus;
import com.api1.entity.Registration;
import com.api1.service.RegistrationService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
 
@RestController
@RequestMapping("/api/v1/registration")

public class RegistrationController {

    private RegistrationService registrationService;

    public RegistrationController(RegistrationService registrationService) {
        this.registrationService = registrationService;
    }

    @GetMapping
    public ResponseEntity<List<RegistrationDto>> getAllRegistration() {
        List<RegistrationDto> dtos = registrationService.getRegistrationsDto();
        return new ResponseEntity<>(dtos, HttpStatus.OK);
    }
    @PostMapping
public ResponseEntity<RegistrationDto>createRegistration(
        @RequestBody RegistrationDto registrationDto
) {
        RegistrationDto regDto = registrationService.createRegistration(registrationDto);
return new ResponseEntity<>(regDto, HttpStatus.CREATED);
    }

    @DeleteMapping
    public ResponseEntity<String>deleteRegistration(
         @RequestParam   long id
    ){
        registrationService.deleteRegistration(id);
        return new ResponseEntity<>("Deleted", HttpStatus.OK);
    }
public ResponseEntity<Registration>updateRegistration(
        @PathVariable long id, @RequestParam Registration registration
){

    Registration updateReg = registrationService.updateRegistration(id,registration);
    return new ResponseEntity<>(updateReg, HttpStatus.OK);
}
}

