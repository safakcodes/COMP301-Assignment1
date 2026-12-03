package edu.yeditepe.comp301.vehicle.controller;

import edu.yeditepe.comp301.vehicle.entity.*;
import edu.yeditepe.comp301.vehicle.service.AppointmentService;
import org.springframework.web.bind.annotation.*;

import java.util.*;
import java.math.*;

@RestController
@RequestMapping("/api")
public class AppointmentController {
    private final AppointmentService s;

    public AppointmentController(AppointmentService s) {
        this.s = s;
    } // TODO: POST /appointments and GET /appointments/{id}.
    @PostMapping("/appointments")
    @ResponseStatus(org.springframework.http.HttpStatus.CREATED)
    public ServiceAppointment create(
            @jakarta.validation.Valid
            @RequestBody edu.yeditepe.comp301.vehicle.dto.AppointmentRequest request) {

        return s.createAppointment(request);
    }

    @GetMapping("/appointments/{id}")
    public ServiceAppointment get(@PathVariable Long id) {
        return s.getAppointment(id);
    }

    @GetMapping("/customers/{id}/appointments")
    public List<ServiceAppointment> customer(@PathVariable Long id) {
        return s.byCustomer(id);
    }

    @GetMapping("/vehicles/{id}/appointments")
    public List<ServiceAppointment> vehicle(@PathVariable Long id) {
        return s.byVehicle(id);
    }

    @GetMapping("/customers/{id}/appointments/total")
    public BigDecimal total(@PathVariable Long id) {
        return s.totalForCustomer(id);
    }
}