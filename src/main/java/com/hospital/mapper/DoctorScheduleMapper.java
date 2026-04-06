package com.hospital.mapper;

import com.hospital.model.DoctorSchedule;
import org.apache.ibatis.annotations.Param;
import java.util.List;
import java.util.Map;

public interface DoctorScheduleMapper {
    DoctorSchedule findById(Integer id);
    List<DoctorSchedule> findByDoctorId(Integer doctorId);
    List<DoctorSchedule> findPending();
    List<DoctorSchedule> findAvailable(Map<String, Object> params);
    List<DoctorSchedule> findAll();
    int insert(DoctorSchedule schedule);
    int update(DoctorSchedule schedule);
    int updateStatus(@Param("id") Integer id, @Param("status") String status, @Param("remark") String remark);
    int incrementCurrentPatients(Integer id);
    int countAll();
    int countByStatus(String status);
}