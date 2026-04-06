package com.hospital.service;

import com.hospital.model.DoctorSchedule;
import java.util.List;
import java.util.Map;

public interface DoctorScheduleService {
    boolean applySchedule(DoctorSchedule schedule);
    boolean approveSchedule(Integer id, String status, String remark);
    List<DoctorSchedule> getPendingApproval();
    List<DoctorSchedule> getDoctorSchedules(Integer doctorId);
    List<DoctorSchedule> getAvailableSchedules(Map<String, Object> params);
    DoctorSchedule findById(Integer id);
    boolean updateCurrentPatients(Integer id, int increment);
    Map<String, Object> getStatistics();
}