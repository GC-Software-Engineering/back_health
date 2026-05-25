package healthcare.com.example.backend.medical_record.entity;

import healthcare.com.example.backend.medical_record.type.SourceType;
import healthcare.com.example.backend.user.entity.User;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "medical_record")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class MedicalRecord {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long recordId;

    // USER 연결 (FK)
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    // 병원 FK (일단 Long으로 단순 처리, 나중에 Hospital entity 붙이면 됨)
    private Long hospitalId;

    @Column(nullable = false)
    private String recordType;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private SourceType sourceType;

    @Column(columnDefinition = "TEXT")
    private String note;

    private LocalDateTime createdAt;
}