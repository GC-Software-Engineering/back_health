package healthcare.com.example.backend.medical_record.service;

import healthcare.com.example.backend.medical_record.dto.MedicalRecordCreateRequest;
import healthcare.com.example.backend.medical_record.entity.MedicalRecord;
import healthcare.com.example.backend.medical_record.repository.MedicalRecordRepository;
import healthcare.com.example.backend.user.entity.User;
import healthcare.com.example.backend.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class MedicalRecordService {

    private final MedicalRecordRepository medicalRecordRepository;
    private final UserRepository userRepository;
    private final MedicalRecordRepository repository;

    public void create(MedicalRecordCreateRequest request) {

        User user = userRepository.findByUserId(request.getUserId())
                .orElseThrow(() -> new IllegalArgumentException("유저 없음"));

        MedicalRecord record = MedicalRecord.builder()
                .user(user)
                .hospitalId(request.getHospitalId())
                .recordType(request.getRecordType())
                .sourceType(request.getSourceType())
                .note(request.getNote())
                .createdAt(LocalDateTime.now())
                .build();

        medicalRecordRepository.save(record);
    }
    public List<MedicalRecord> findByUserId(Long userId) {
        return medicalRecordRepository.findByUserUserId(userId);
    }
}