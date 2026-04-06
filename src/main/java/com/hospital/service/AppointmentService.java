package com.hospital.service;

import com.hospital.model.Appointment;
import java.util.List;
import java.util.Map;

public interface AppointmentService {
    boolean bookAppointment(Appointment appointment);
    boolean approveAppointment(Integer id, String status, String remark);
    List<Appointment> getPendingApproval();
    List<Appointment> getPatientAppointments(Integer patientId);
    List<Appointment> getDoctorAppointments(Integer doctorId);
    Appointment findById(Integer id);
    boolean cancelAppointment(Integer id);
    Map<String, Object> getStatistics();
}