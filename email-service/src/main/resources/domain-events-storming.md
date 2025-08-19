# 봉장부 2.0 회계 도메인 이벤트 스토밍

## 문서 개요
- **작성일**: 2025-01-14
- **목적**: 회계 관리 도메인의 핵심 비즈니스 이벤트 식별 및 분류
- **범위**: 학생회 재무 관리 전체 프로세스
- **방법론**: Domain-Driven Design Event Storming

---

## 1. 조직 관리 관련 이벤트

### 조직 생명주기
```
OrganizationCreated              # 조직(학과/학생회) 생성됨
OrganizationActivated            # 조직 활성화됨
OrganizationDeactivated          # 조직 비활성화됨
OrganizationDeleted              # 조직 삭제됨
OrganizationProfileUpdated       # 조직 프로필 수정됨
```

### 조직 설정 관리
```
OrganizationBudgetLimitSet       # 조직 예산 한도 설정됨
OrganizationFiscalYearChanged    # 조직 회계연도 변경됨
OrganizationApprovalPolicySet    # 조직 승인 정책 설정됨
OrganizationMemberLimitSet       # 조직 회원 수 제한 설정됨
```

---

## 2. 회원 권한 관리 이벤트

### 권한 부여/해제
```
MemberJoinedOrganization         # 회원이 조직에 가입함
MemberLeftOrganization           # 회원이 조직을 탈퇴함
MemberRoleAssigned               # 회원에게 역할 부여됨
MemberRoleRevoked                # 회원 역할이 해제됨
MemberRoleChanged                # 회원 역할이 변경됨
```

### 특수 권한 관리
```
TreasurerAssigned                # 회계 담당자 임명됨
TreasurerChanged                 # 회계 담당자 변경됨
ApproverAssigned                 # 승인권자 임명됨
ApproverRemoved                  # 승인권자 해제됨
DelegateApprovalGranted          # 위임 승인 권한 부여됨
```

---

## 3. 장부 관리 이벤트

### 장부 생명주기
```
AccountBookCreated               # 장부 생성됨
AccountBookActivated             # 장부 활성화됨
AccountBookClosed                # 장부 마감됨
AccountBookArchived              # 장부 보관됨
AccountBookDeleted               # 장부 삭제됨
```

### 장부 설정 관리
```
AccountBookTitleChanged          # 장부 제목 변경됨
AccountBookDescriptionUpdated    # 장부 설명 수정됨
AccountBookCategorySet           # 장부 분류 설정됨
AccountBookAccessLevelChanged    # 장부 접근 권한 변경됨
AccountBookBudgetLimitSet        # 장부 예산 한도 설정됨
```

---

## 4. 재무 거래 이벤트

### 수입 관련
```
IncomeRegistered                 # 수입 등록됨
IncomeApproved                   # 수입 승인됨
IncomeRejected                   # 수입 거부됨
IncomeModified                   # 수입 내역 수정됨
IncomeCancelled                  # 수입 취소됨
IncomeReceiptAttached            # 수입 영수증 첨부됨
```

### 지출 관련
```
ExpenseRegistered                # 지출 등록됨
ExpenseSubmittedForApproval      # 지출 승인 요청됨
ExpenseApproved                  # 지출 승인됨
ExpenseRejected                  # 지출 거부됨
ExpensePartiallyApproved         # 지출 부분 승인됨
ExpenseModified                  # 지출 내역 수정됨
ExpenseCancelled                 # 지출 취소됨
ExpenseReceiptAttached           # 지출 영수증 첨부됨
ExpenseReceiptValidated          # 지출 영수증 검증됨
```

### 이체 관련
```
TransferInitiated                # 계좌 이체 시작됨
TransferCompleted                # 계좌 이체 완료됨
TransferFailed                   # 계좌 이체 실패함
TransferCancelled                # 계좌 이체 취소됨
```

---

## 5. 승인 워크플로우 이벤트

### 승인 프로세스
```
ApprovalWorkflowStarted          # 승인 워크플로우 시작됨
ApprovalRequested                # 승인 요청됨
ApprovalDelegated                # 승인 위임됨
ApprovalEscalated                # 승인 에스컬레이션됨
ApprovalTimeoutOccurred          # 승인 시간 초과됨
```

### 승인 결과
```
FirstApprovalGranted             # 1차 승인됨
SecondApprovalGranted            # 2차 승인됨
FinalApprovalGranted             # 최종 승인됨
ApprovalRejectedByFirstApprover  # 1차 승인자에 의해 거부됨
ApprovalRejectedBySecondApprover # 2차 승인자에 의해 거부됨
ApprovalWithdrawn                # 승인 요청 철회됨
```

### 승인 정책
```
ApprovalPolicyCreated            # 승인 정책 생성됨
ApprovalPolicyModified           # 승인 정책 수정됨
ApprovalLimitChanged             # 승인 한도 변경됨
ApprovalThresholdAdjusted        # 승인 임계값 조정됨
```

---

## 6. 영수증 및 증빙 관리 이벤트

### 영수증 처리
```
ReceiptUploaded                  # 영수증 업로드됨
ReceiptOCRProcessed              # 영수증 OCR 처리됨
ReceiptDataExtracted             # 영수증 데이터 추출됨
ReceiptValidated                 # 영수증 검증됨
ReceiptRejected                  # 영수증 거부됨
ReceiptManuallyEntered           # 영수증 수동 입력됨
```

### 증빙 관리
```
DocumentAttached                 # 증빙 서류 첨부됨
DocumentValidated                # 증빙 서류 검증됨
DocumentExpired                  # 증빙 서류 만료됨
DocumentArchived                 # 증빙 서류 보관됨
DocumentDeleted                  # 증빙 서류 삭제됨
```

---

## 7. 예산 관리 이벤트

### 예산 계획
```
BudgetPlanCreated                # 예산 계획 생성됨
BudgetPlanApproved               # 예산 계획 승인됨
BudgetPlanModified               # 예산 계획 수정됨
BudgetPlanRejected               # 예산 계획 거부됨
BudgetAllocationChanged          # 예산 배분 변경됨
```

### 예산 실행
```
BudgetExceeded                   # 예산 초과됨
BudgetWarningTriggered           # 예산 경고 발생됨
BudgetReserved                   # 예산 예약됨
BudgetReleased                   # 예산 해제됨
BudgetTransferred                # 예산 이전됨
```

---

## 8. 알림 및 커뮤니케이션 이벤트

### 시스템 알림
```
NotificationSent                 # 알림 발송됨
NotificationRead                 # 알림 읽음됨
NotificationExpired              # 알림 만료됨
ReminderScheduled                # 리마인더 예약됨
ReminderSent                     # 리마인더 발송됨
```

### 커뮤니케이션
```
MessageSentToApprover            # 승인자에게 메시지 발송됨
CommentAddedToTransaction        # 거래에 댓글 추가됨
FeedbackProvidedOnRejection      # 거부 사유 피드백 제공됨
ClarificationRequested           # 명확화 요청됨
```

---

## 9. 보고서 및 분석 이벤트

### 보고서 생성
```
MonthlyReportGenerated           # 월간 보고서 생성됨
QuarterlyReportGenerated         # 분기 보고서 생성됨
AnnualReportGenerated            # 연간 보고서 생성됨
CustomReportGenerated            # 맞춤 보고서 생성됨
```

### 데이터 분석
```
FinancialAnalysisCompleted       # 재무 분석 완료됨
BudgetVarianceAnalyzed           # 예산 차이 분석됨
SpendingPatternIdentified        # 지출 패턴 식별됨
AnomalyDetected                  # 이상 거래 감지됨
```

---

## 10. 시스템 관리 이벤트

### 데이터 관리
```
DataBackupCompleted              # 데이터 백업 완료됨
DataRestoreCompleted             # 데이터 복구 완료됨
DataArchived                     # 데이터 보관됨
DataPurged                       # 데이터 삭제됨
```

### 보안 및 감사
```
LoginAttemptRecorded             # 로그인 시도 기록됨
UnauthorizedAccessDetected       # 무권한 접근 감지됨
AuditLogGenerated                # 감사 로그 생성됨
SecurityViolationDetected        # 보안 위반 감지됨
PasswordPolicyViolated           # 비밀번호 정책 위반됨
```

### 시스템 성능
```
PerformanceThresholdExceeded     # 성능 임계치 초과됨
SystemMaintenanceScheduled       # 시스템 점검 예약됨
SystemMaintenanceCompleted       # 시스템 점검 완료됨
```

---

## 11. 학생회 특화 이벤트

### 신입생 온보딩
```
QRCodeGenerated                  # QR 코드 생성됨
NewMemberInvited                 # 신입회원 초대됨
BulkRegistrationCompleted        # 대량 등록 완료됨
WelcomeEventCreated              # 환영회 이벤트 생성됨
```

### 학기별 관리
```
SemesterStarted                  # 학기 시작됨
SemesterEnded                    # 학기 종료됨
GraduationProcessed              # 졸업 처리됨
FreshmanIntegrationCompleted     # 신입생 통합 완료됨
```

### 행사 관리
```
EventBudgetAllocated             # 행사 예산 배정됨
EventExpenseReported             # 행사 비용 보고됨
EventFinancialSummaryGenerated   # 행사 재무 요약 생성됨
```

---

## 12. 통합 및 외부 연동 이벤트

### 외부 시스템 연동
```
BankAPIConnected                 # 은행 API 연결됨
PaymentGatewayIntegrated         # 결제 게이트웨이 통합됨
AccountingSoftwareSync           # 회계 소프트웨어 동기화됨
```

### 데이터 동기화
```
ExternalDataImported             # 외부 데이터 가져옴됨
DataExportCompleted              # 데이터 내보내기 완료됨
SynchronizationFailed            # 동기화 실패됨
ConflictResolved                 # 충돌 해결됨
```

---

## 이벤트 분류 체계

### 비즈니스 임팩트별 분류
- **Critical**: 승인, 거래 생성/수정, 예산 초과
- **High**: 권한 변경, 정책 수정, 보안 이벤트
- **Medium**: 알림, 보고서 생성, 데이터 동기화
- **Low**: 로그인, 조회, 일반적인 CRUD 작업

### 도메인별 분류
- **Core Finance**: 수입/지출/이체 관련 이벤트
- **Approval**: 승인 워크플로우 관련 이벤트
- **Organization**: 조직 및 권한 관리 이벤트
- **Document**: 영수증 및 증빙 관리 이벤트
- **System**: 시스템 운영 및 보안 이벤트

### 시간적 특성별 분류
- **Real-time**: 즉시 처리가 필요한 이벤트
- **Batch**: 일괄 처리 가능한 이벤트
- **Scheduled**: 정기적으로 발생하는 이벤트
- **Event-driven**: 다른 이벤트에 의해 트리거되는 이벤트

---

## 이벤트 활용 방안

### 1. 이벤트 소싱 아키텍처
- 모든 상태 변경을 이벤트로 기록
- 이벤트 스트림을 통한 시스템 상태 재구성
- 감사 추적 및 디버깅 지원

### 2. CQRS 패턴 적용
- Command: 상태 변경 이벤트
- Query: 읽기 전용 모델 구성
- 성능 최적화 및 확장성 확보

### 3. 마이크로서비스 통신
- 이벤트 기반 비동기 통신
- 서비스 간 느슨한 결합
- 확장성 및 장애 격리

### 4. 비즈니스 인텔리전스
- 이벤트 스트림 분석을 통한 인사이트 도출
- 실시간 대시보드 구성
- 예측 분석 및 의사결정 지원

---

## 구현 고려사항

### 이벤트 설계 원칙
1. **명확한 네이밍**: 과거형 동사 사용 (CreatedEvent, ApprovedEvent)
2. **불변성**: 이벤트는 발생 후 변경 불가
3. **완전성**: 이벤트 자체로 충분한 정보 포함
4. **버전 관리**: 이벤트 스키마 진화 고려

### 기술적 구현
1. **이벤트 스토어**: EventStore, Apache Kafka 고려
2. **직렬화**: JSON, Avro, Protobuf 중 선택
3. **스키마 관리**: Schema Registry 활용
4. **모니터링**: 이벤트 처리 상태 및 성능 모니터링

---

## 다음 단계

1. **이벤트 우선순위**: MVP 범위에 포함될 핵심 이벤트 선별
2. **이벤트 모델링**: 각 이벤트의 상세 스키마 정의
3. **워크플로우 설계**: 이벤트 간의 관계 및 처리 흐름 정의
4. **구현 계획**: 단계별 이벤트 구현 로드맵 수립