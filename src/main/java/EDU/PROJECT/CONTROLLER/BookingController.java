package EDU.PROJECT.CONTROLLER;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import EDU.PROJECT.ENTITY.Customer;
import EDU.PROJECT.REPOSITORY.CustomerRepository;

@RestController
@CrossOrigin("*")
public class BookingController {

   @Autowired
    private CustomerRepository customerRepository;

    @PostMapping("/saveCustomer")
    public String saveCustomer(@RequestBody Customer customer) {

       customerRepository.save(customer);
        return "Customer Saved Successfully";
    }
    
    @PostMapping("/saveVehicle")
    public String saveVehicle(@RequestBody Customer customer) {

        Customer latestCustomer =
                customerRepository.findTopByOrderByIdDesc();

        latestCustomer.setVehicleType(customer.getVehicleType());
        latestCustomer.setVehicleDays(customer.getVehicleDays());

        customerRepository.save(latestCustomer);

        return "Vehicle Details Saved Successfully";
    }
}