# Lab3_FizzBuzz

โปรเจกต์ **Fizz Buzz** พัฒนาด้วยภาษา **Java** ตามกระบวนการ **Test-Driven Development (TDD)** โดยใช้ **JUnit** ทำ Unit Testing
เป็นส่วนหนึ่งของ Lab#3 – Configuration Management using Git
รายวิชา CP353004 Software Engineering ปีการศึกษา 2/2569 วิทยาลัยการคอมพิวเตอร์ มหาวิทยาลัยขอนแก่น

## โจทย์

แสดงผลตัวเลขจำนวนเต็ม 1–100 โดยมีเงื่อนไข

| เงื่อนไข | ผลลัพธ์ที่แสดง |
|---|---|
| เป็นผลคูณของ 3 | `Fizz` |
| เป็นผลคูณของ 5 | `Buzz` |
| เป็นผลคูณของทั้ง 3 และ 5 | `FizzBuzz` |
| กรณีอื่น | ตัวเลขนั้น |

ตัวอย่างผลลัพธ์: `1, 2, Fizz, 4, Buzz, Fizz, 7, 8, Fizz, Buzz, 11, Fizz, 13, 14, FizzBuzz, ...`

## สมาชิกทีม

| ชื่อ-นามสกุล | รหัสนักศึกษา | บทบาทหน้าที่ | Branch |
|---|---|---|---|
| โยโกะ คามิโจ | 673380302-8 | เขียนโค้ดเงื่อนไข FizzBuzz | `Yoko_3028` |
| จิรัชญา เป้าจันทึก | 673380510-1 | เขียน Junit Test | `Jiratchaya_5101` |
| ศรัณย์ พาพรชัย | 673380515-1 | ตรวจความเรียบร้อย | `Sarun_5151` |
| อภิวิชญ์ เอกะ | 673380517-7 | เขียนโค้ดเงื่อนไข Fizz, Buzz / Tester | `Apiwich_5177` |

## โครงสร้างโปรเจกต์

```
Lab3_FizzBuzz/
├── README.md              # ไฟล์นี้
├── AboutMyTeam/
│   └── TeamWorkflow.md    # สมาชิกและกระบวนการทำงานของทีม
└── Project/               # Source code และ Unit test
    ├── src/
    └── test/
```

## เทคโนโลยีที่ใช้

- Java (JDK 17 ขึ้นไป)
- JUnit 5
- Git / GitHub

## วิธีรันโปรแกรมและทดสอบ

```bash
# โคลนโปรเจกต์
git clone https://github.com/leeLnwCode/Lab3_FizzBuzz.git
cd Lab3_FizzBuzz/Project

# รัน Unit test (ปรับตามเครื่องมือที่ทีมใช้)
mvn test        # กรณีใช้ Maven
gradle test     # กรณีใช้ Gradle
```

## กระบวนการทำงาน

ทีมใช้ Branch ส่วนตัวของแต่ละคน และรวมงานเข้า `main` เมื่อ test ผ่านทั้งหมด
รายละเอียดดูที่ [AboutMyTeam/TeamWorkflow.md](AboutMyTeam/TeamWorkflow.md)
