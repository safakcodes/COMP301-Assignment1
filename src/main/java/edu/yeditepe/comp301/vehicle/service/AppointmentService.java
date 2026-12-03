package edu.yeditepe.comp301.vehicle.service;

import edu.yeditepe.comp301.vehicle.client.PartsInventoryClient;
import edu.yeditepe.comp301.vehicle.entity.*;
import edu.yeditepe.comp301.vehicle.repository.*;
import org.springframework.stereotype.Service;

import java.math.*;
import java.util.*;

@Service
public class AppointmentService {
    private final CustomerRepository customers;
    private final VehicleRepository vehicles;
    private final ServiceAppointmentRepository appointments;
    private final PartsInventoryClient inventory;

    public AppointmentService(CustomerRepository c, VehicleRepository v, ServiceAppointmentRepository a, PartsInventoryClient i) {
        customers = c;
        vehicles = v;
        appointments = a;
        inventory = i;
    } // TODO: create/retrieve appointment, validate customer/vehicle ownership, check every part remotely, calculate server-side totals and persist only if all stock checks pass.

    public ServiceAppointment createAppointment(
            edu.yeditepe.comp301.vehicle.dto.AppointmentRequest request) {
        Customer customer = customers.findById(request.customerId()).orElseThrow();

        Vehicle vehicle = vehicles.findById(request.vehicleId()).orElseThrow();

        if (!vehicle.getCustomer().getId().equals(customer.getId())) {
            throw new IllegalArgumentException("Invalid vehicle ownership.");
        }

        ServiceAppointment appointment = new ServiceAppointment(
                request.appointmentDate(),
                "PENDING",
                customer,
                vehicle
        );

        BigDecimal total = BigDecimal.ZERO;

        for (var item : request.items()) {
            var part = inventory.getPart(item.partId());
            var availability = inventory.checkAvailability(
                    item.partId(),
                    item.quantity()
            );

            if (!availability.available()) {
                throw new IllegalStateException("Insufficient stock");
            }

            AppointmentItem appointmentItem = new AppointmentItem(
                    item.description(),
                    item.partId(),
                    item.quantity(),
                    part.unitPrice()
            );

            appointment.addItem(appointmentItem);

            BigDecimal subtotal = part.unitPrice().multiply(
                    BigDecimal.valueOf(item.quantity())
            );

            total = total.add(subtotal);
        }

        appointment.setEstimatedTotal(total);

        return appointments.save(appointment);
    }

    public ServiceAppointment getAppointment(Long id) {
        return appointments.findById(id).orElseThrow();
    }

    public List<ServiceAppointment> byCustomer(Long id) {
        return appointments.findByCustomerIdJpql(id);
    }

    public List<ServiceAppointment> byVehicle(Long id) {
        return appointments.findByVehicleOrdered(id);
    }

    public BigDecimal totalForCustomer(Long id) {
        return appointments.totalByCustomer(id);
    }
}