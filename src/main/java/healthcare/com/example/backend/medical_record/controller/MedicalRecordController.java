package healthcare.com.example.backend.medical_record.controller;

import healthcare.com.example.backend.medical_record.dto.MedicalRecordCreateRequest;
import healthcare.com.example.backend.medical_record.entity.MedicalRecord;
import healthcare.com.example.backend.medical_record.service.MedicalRecordService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:3000") // CORS 허용 유지
@RequestMapping("/api/medical_records")
public class MedicalRecordController {

    // 깔끔하게 하나로 통일 (Lombok의 @RequiredArgsConstructor가 자동으로 의존성을 주입해 줍니다)
    private final MedicalRecordService medicalRecordService;

    @PostMapping
    public String create(@RequestBody MedicalRecordCreateRequest request) {
        medicalRecordService.create(request);
        return "MEDICAL_RECORD 생성 완료";
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<MedicalRecord>> get(@PathVariable Long userId) {
        // 통일된 변수명으로 변경
        return ResponseEntity.ok(medicalRecordService.findByUserId(userId));
    }
}