
package com.example.demo.Service;

import java.util.List;
import java.util.Set;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.example.demo.DAO.VehicleServiceDAO;
import com.example.demo.Model.VehicleServiceEntity;

@Service
public class VehicleServiceService {

    private final VehicleServiceDAO dao;

    private static final Set<String> STATUSES = Set.of(
            "PENDING", "IN_PROGRESS", "COMPLETED");

    public VehicleServiceService(VehicleServiceDAO dao) {
        this.dao = dao;
    }

    public VehicleServiceEntity addService(
            VehicleServiceEntity service) {

        validateService(service);

        if (service.getServiceStatus() == null
                || service.getServiceStatus().isBlank()) {
            service.setServiceStatus("PENDING");
        }

        validateStatus(service.getServiceStatus());

        service.setServiceStatus(
                service.getServiceStatus().toUpperCase());

        service.setId(null);

        return dao.save(service);
    }

    public List<VehicleServiceEntity> getAllServices() {
        return dao.findAll();
    }

    public VehicleServiceEntity getServiceById(Integer id) {
        VehicleServiceEntity service = dao.findById(id);

        if (service == null) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND, "Vehicle service not found");
        }

        return service;
    }

    public VehicleServiceEntity updateService(
            Integer id, VehicleServiceEntity newService) {

        VehicleServiceEntity existing = getServiceById(id);

        validateService(newService);

        if (newService.getServiceStatus() == null
                || newService.getServiceStatus().isBlank()) {
            newService.setServiceStatus("PENDING");
        }

        validateStatus(newService.getServiceStatus());

        existing.setCustomerName(newService.getCustomerName());
        existing.setPhoneNumber(newService.getPhoneNumber());
        existing.setVehicleNumber(newService.getVehicleNumber());
        existing.setVehicleModel(newService.getVehicleModel());
        existing.setServiceType(newService.getServiceType());
        existing.setServiceCharge(newService.getServiceCharge());
        existing.setServiceDate(newService.getServiceDate());
        existing.setServiceStatus(
                newService.getServiceStatus().toUpperCase());

        return dao.save(existing);
    }

    public String deleteService(Integer id) {
        getServiceById(id);
        dao.deleteById(id);
        return "Vehicle service deleted successfully";
    }

    public List<VehicleServiceEntity> getByVehicleNumber(String number) {
        return dao.findByVehicleNumber(number);
    }

    public List<VehicleServiceEntity> getByStatus(String status) {
        validateStatus(status);
        return dao.findByStatus(status.toUpperCase());
    }

    public List<VehicleServiceEntity> getByCustomer(String name) {
        return dao.findByCustomer(name);
    }

    private void validateService(VehicleServiceEntity service) {
        if (service == null
                || service.getCustomerName() == null
                || service.getCustomerName().isBlank()
                || service.getPhoneNumber() == null
                || service.getPhoneNumber().isBlank()
                || service.getVehicleNumber() == null
                || service.getVehicleNumber().isBlank()
                || service.getServiceType() == null
                || service.getServiceType().isBlank()
                || service.getServiceDate() == null) {

            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Customer, phone, vehicle number, service type and date are required");
        }

        if (service.getServiceCharge() == null
                || !Double.isFinite(service.getServiceCharge())
                || service.getServiceCharge() <= 0) {

            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Service charge must be greater than zero");
        }
    }

    private void validateStatus(String status) {
        if (status == null
                || !STATUSES.contains(status.toUpperCase())) {

            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Status must be PENDING, IN_PROGRESS or COMPLETED");
        }
    }
}
