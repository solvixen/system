package com.hospital.mapper;

import com.hospital.model.Appointment;
import org.apache.ibatis.annotations.Param;
import java.util.List;

public interface AppointmentMapper {
    Appointment findById(Integer id);
    List<Appointment> findByPatientId(Integer patientId);
    List<Appointment> findByDoctorId(Integer doctorId);
    List<Appointment> findByScheduleId(Integer scheduleId);
    List<Appointment> findPending();
    List<Appointment> findAll();
    int insert(Appointment appointment);
    int update(Appointment appointment);
    int updateStatus(@Param("id") Integer id, @Param("status") String status, @Param("remark") String remark);
    int cancel(Integer id);
    int countAll();
    int countByStatus(String status);
}