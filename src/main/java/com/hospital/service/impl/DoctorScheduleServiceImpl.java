package com.hospital.service.impl;

import com.hospital.mapper.DoctorScheduleMapper;
import com.hospital.model.DoctorSchedule;
import com.hospital.service.DoctorScheduleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class DoctorScheduleServiceImpl implements DoctorScheduleService {

    @Autowired
    private DoctorScheduleMapper scheduleMapper;

    @Override
    @Transactional
    public boolean applySchedule(DoctorSchedule schedule) {
        return scheduleMapper.insert(schedule) > 0;
    }

    @Override
    @Transactional
    public boolean approveSchedule(Integer id, String status, String remark) {
        return scheduleMapper.updateStatus(id, status, remark) > 0;
    }

    @Override
    public List<DoctorSchedule> getPendingApproval() {
        return scheduleMapper.findPending();
    }

    @Override
    public List<DoctorSchedule> getDoctorSchedules(Integer doctorId) {
        return scheduleMapper.findByDoctorId(doctorId);
    }

    @Override
    public List<DoctorSchedule> getAvailableSchedules(Map<String, Object> params) {
        return scheduleMapper.findAvailable(params);
    }

    @Override
    public DoctorSchedule findById(Integer id) {
        return scheduleMapper.findById(id);
    }

    @Override
    @Transactional
    public boolean updateCurrentPatients(Integer id, int increment) {
        if (increment > 0) {
            return scheduleMapper.incrementCurrentPatients(id) > 0;
        }
        return true;
    }

    @Override
    public Map<String, Object> getStatistics() {
        Map<String, Object> stats = new HashMap<>();
        stats.put("totalSchedules", scheduleMapper.countAll());
        stats.put("approvedSchedules", scheduleMapper.countByStatus("approved"));
        stats.put("pendingSchedules", scheduleMapper.countByStatus("pending"));
        return stats;
    }
}