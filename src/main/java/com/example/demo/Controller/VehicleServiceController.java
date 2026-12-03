
package com.example.demo.Controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.example.demo.Model.VehicleServiceEntity;
import com.example.demo.Service.VehicleServiceService;

@RestController
@RequestMapping("/api/vehicle-services")
@CrossOrigin(origins = "*")
public class VehicleServiceController {

    private final VehicleServiceService service;

    public VehicleServiceController(VehicleServiceService service) {
        this.service = service;
    }

    @PostMapping
    public VehicleServiceEntity addService(
            @RequestBody VehicleServiceEntity serviceEntity) {
        return service.addService(serviceEntity);
    }

    @GetMapping
    public List<VehicleServiceEntity> getAllServices() {
        return service.getAllServices();
    }

    @GetMapping("/{id}")
    public VehicleServiceEntity getServiceById(
            @PathVariable Integer id) {
        return service.getServiceById(id);
    }

    @PutMapping("/{id}")
    public VehicleServiceEntity updateService(
            @PathVariable Integer id,
            @RequestBody VehicleServiceEntity serviceEntity) {
        return service.updateService(id, serviceEntity);
    }

    @DeleteMapping("/{id}")
    public String deleteService(@PathVariable Integer id) {
        return service.deleteService(id);
    }

    @GetMapping("/vehicle/{number}")
    public List<VehicleServiceEntity> getByVehicleNumber(
            @PathVariable String number) {
        return service.getByVehicleNumber(number);
    }

    @GetMapping("/status/{status}")
    public List<VehicleServiceEntity> getByStatus(
            @PathVariable String status) {
        return service.getByStatus(status);
    }

    @GetMapping("/customer/{name}")
    public List<VehicleServiceEntity> getByCustomer(
            @PathVariable String name) {
        return service.getByCustomer(name);
    }
}
