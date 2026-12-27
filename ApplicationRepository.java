package com.campus.placement.repository;
import com.campus.placement.model.JobApplication;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;
public interface ApplicationRepository extends JpaRepository<JobApplication,Long> {
    boolean existsByStudentIdAndJobId(Long studentId, Long jobId);
    List<JobApplication> findByStudentIdOrderByAppliedAtDesc(Long studentId);
    List<JobApplication> findAllByOrderByAppliedAtDesc();
    List<JobApplication> findByJobRecruiterIdOrderByAppliedAtDesc(Long recruiterId);
    Optional<JobApplication> findByIdAndJobRecruiterId(Long id, Long recruiterId);
}
