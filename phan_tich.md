# Phan tich: JSON Log vs Text Log

## Ly do 1: Kha nang phan tich cu phap tu dong (Machine-Parseable)

JSON log co cau truc ro rang voi cac cap key-value (vi du: "level": "ERROR", "timestamp": "2024-01-01T10:00:00", "requestId": "abc-123", "message": "Dut ket noi DB"). Khi day len ELK hoac Datadog, cac he thong nay co the tu dong trich xuat (parse) tung truong du lieu ma khong can viet regex phuc tap. Dieu nay cho phep tao dashboard, bieu do loi theo thoi gian thuc, loc log theo requestId hoac errorCode chi bang vai cu click. Voi text log, he thong phai dung regex de tach du lieu, de bi loi khi format log thay doi va khong the index chinh xac cac truong.

## Ly do 2: Ho tro truy vet phan tan (Distributed Tracing) qua MDC

JSON log cho phep nhung cac truong metadata nhu requestId, userId, serviceName truc tiep vao moi dong log duoi dang truong JSON rieng biet. Khi mot request di qua nhieu microservice, requestId duoc truyen qua MDC se xuat hien nhu mot truong doc lap trong JSON, giup he thong ELK/Datadog de dang loc va nhom tat ca log cua cung mot request chi bang cau query don gian (vi du: requestId = "abc-123"). Voi text log, requestId bi lan vao chuoi message, viec tim kiem va lien ket log giua cac service tro nen cuc ky kho khan va thieu chinh xac.
