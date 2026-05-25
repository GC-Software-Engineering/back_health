package healthcare.com.example.backend.medical_record.dto;

import healthcare.com.example.backend.medical_record.type.SourceType;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class MedicalRecordCreateRequest {

    private Long userId;

    private Long hospitalId;

    private String recordType;

    private SourceType sourceType;

    private String note;
}