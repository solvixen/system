package com.hospital.service.impl;

import com.hospital.mapper.AppointmentMapper;
import com.hospital.mapper.DoctorScheduleMapper;
import com.hospital.model.Appointment;
import com.hospital.service.AppointmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class AppointmentServiceImpl implements AppointmentService {

    @Autowired
    private AppointmentMapper appointmentMapper;

    @Autowired
    private DoctorScheduleMapper scheduleMapper;

    @Override
    @Transactional
    public boolean bookAppointment(Appointment appointment) {
        // 检查号源是否充足
        DoctorScheduleMapper scheduleMapper = null;
        com.hospital.model.DoctorSchedule schedule = scheduleMapper.findById(appointment.getScheduleId());
        if (schedule != null && schedule.getCurrentPatients() < schedule.getMaxPatients()) {
            return appointmentMapper.insert(appointment) > 0;
        }
        return false;
    }

    @Override
    @Transactional
    public boolean approveAppointment(Integer id, String status, String remark) {
        if ("confirmed".equals(status)) {
            Appointment appointment = appointmentMapper.findById(id);
            if (appointment != null) {
                scheduleMapper.incrementCurrentPatients(appointment.getScheduleId());
            }
        }
        return appointmentMapper.updateStatus(id, status, remark) > 0;
    }

    @Override
    public List<Appointment> getPendingApproval() {
        return appointmentMapper.findPending();
    }

    @Override
    public List<Appointment> getPatientAppointments(Integer patientId) {
        return appointmentMapper.findByPatientId(patientId);
    }

    @Override
    public List<Appointment> getDoctorAppointments(Integer doctorId) {
        return appointmentMapper.findByDoctorId(doctorId);
    }

    @Override
    public Appointment findById(Integer id) {
        return appointmentMapper.findById(id);
    }

    @Override
    @Transactional
    public boolean cancelAppointment(Integer id) {
        return appointmentMapper.cancel(id) > 0;
    }

    @Override
    public Map<String, Object> getStatistics() {
        Map<String, Object> stats = new HashMap<>();
        stats.put("totalAppointments", appointmentMapper.countAll());
        stats.put("confirmedAppointments", appointmentMapper.countByStatus("confirmed"));
        stats.put("pendingAppointments", appointmentMapper.countByStatus("pending"));
        stats.put("cancelledAppointments", appointmentMapper.countByStatus("cancelled"));
        return stats;
    }
}