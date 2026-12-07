# Team Workflow

## 1. สมาชิกในทีม

| ชื่อ-นามสกุล | รหัสนักศึกษา | บทบาทหน้าที่ | Branch |
|---|---|---|---|
| โยโกะ คามิโจ | 673380302-8 | เขียนโค้ดเงื่อนไข FizzBuzz | `Yoko_3028` |
| จิรัชญา เป้าจันทึก | 673380510-1 | เขียน Junit Test | `Jiratchaya_5101` |
| ศรัณย์ พาพรชัย | 673380515-1 | ตรวจความเรียบร้อย | `Sarun_5151` |
| อภิวิชญ์ เอกะ | 673380517-7 | เขียนโค้ดเงื่อนไข Fizz, Buzz / Tester | `Apiwich_5177` |


## 2. ขั้นตอนการทำงานร่วมกัน

1. **เตรียมงาน** – Clone repository ลงเครื่อง แล้วสลับไปที่ Branch ของตนเอง
   ```bash
   git clone https://github.com/leeLnwCode/Lab3_FizzBuzz.git
   git checkout ชื่อ_xxxx
   ```
2. **ดึงงานล่าสุดก่อนเริ่มทุกครั้ง**
   ```bash
   git pull origin main
   ```
3. **พัฒนาแบบ TDD** ในส่วนงานที่ได้รับ
   - 🔴 **Red** – เขียน JUnit test ที่ล้มเหลวก่อน
   - 🟢 **Green** – เขียนโค้ดน้อยที่สุดให้ test ผ่าน
   - 🔵 **Refactor** – ปรับปรุงโค้ดโดยให้ test ยังผ่าน
     
4. **Commit** พร้อมข้อความที่สื่อความหมาย
   ```bash
   git add .
   git commit -m "Add Fizz rule with unit test"
   ```
5. **Push ขึ้น Branch ของตนเอง**
   ```bash
   git push origin ชื่อ_xxxx
   ```
6. **ตรวจสอบก่อน Merge** – รัน test ทั้งหมดในเครื่อง ต้องผ่านทุกข้อ และแจ้งทีมในกลุ่มแชต
7. **Merge เข้า `main`** (ผ่าน Pull Request อย่างน้อย 1 คน review หรือ merge ด้วยตนเองตามที่ทีมตกลง)
   ```bash
   git checkout main
   git pull origin main
   git merge ชื่อ_xxxx
   git push origin main
   ```
8. **เพิ่มไฟล์ `About_Author.md`** บน Branch ของตนเอง โดย Copy เนื้อหาจาก `Startfile.txt` ของกิจกรรม 3.1 แล้ว Commit และ Push

## 3. กติกาการ Commit Message

- ขึ้นต้นด้วยกริยา เช่น `Add`, `Fix`, `Update`, `Refactor`
- สั้น กระชับ บอกว่าทำอะไร เช่น `Add Buzz rule with unit test`
- 1 commit ต่อ 1 งานย่อย หลีกเลี่ยง commit ใหญ่ที่รวมหลายเรื่อง

## 4. การแก้ไข Conflict

1. ผู้ที่ Merge แล้วเกิด Conflict แจ้งในกลุ่มทันที
2. เปิดไฟล์ที่ Conflict ดูส่วน `<<<<<<<`, `=======`, `>>>>>>>`
3. สมาชิกที่เกี่ยวข้องปรึกษากันว่าจะเก็บโค้ดฝั่งใด หรือรวมกัน
4. แก้ไขไฟล์ รันทดสอบ แล้ว Commit
   ```bash
   git add <ไฟล์ที่แก้>
   git commit -m "Resolve merge conflict in <ไฟล์>"
   ```

## 5. การสื่อสารของทีม

- ช่องทางหลัก: (เช่น Group Chat / Discord)
- นัดประชุมสั้น ๆ: (เช่น ก่อนและหลังชั่วโมงปฏิบัติการ)
- แจ้งสมาชิกทุกครั้งก่อนและหลัง Merge เข้า `main`
