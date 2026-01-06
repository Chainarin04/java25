void main() {
    IO.println("--- โปรแกรมคำนวณเกรดเฉลี่ย (Java 25 Interactive) ---");

    // 1. รับจำนวนวิชาทั้งหมด
    // IO.readln จะรับค่าเป็น String เสมอ เราจึงต้องแปลงเป็น int
    String numStr = IO.readln("ระบุจำนวนวิชาทั้งหมด: ");
    int numSubjects = Integer.parseInt(numStr);

    var totalPoints = 0.0;
    var totalCredits = 0;

    // 2. วนลูปรับข้อมูลทีละวิชา
    for (int i = 1; i <= numSubjects; i++) {
        IO.println(""); // เว้นบรรทัด
        IO.println("[วิชาที่ " + i + "]");

        // รับเกรด (รับเสร็จแปลงเป็นตัวพิมพ์ใหญ่ทันที)
        var grade = IO.readln("  > กรอกเกรด (A, B+, ...): ").toUpperCase();

        // รับหน่วยกิต
        var creditStr = IO.readln("  > กรอกหน่วยกิต (เช่น 3): ");
        var credit = Integer.parseInt(creditStr);

        // 3. คำนวณ (Logic เดิม)
        Double gradeValue = switch (grade) {
            case "A"  -> 4.0;
            case "B+" -> 3.5;
            case "B"  -> 3.0;
            case "C+" -> 2.5;
            case "C"  -> 2.0;
            case "D+" -> 1.5;
            case "D"  -> 1.0;
            case "E"  -> null; 
            default   -> null;
        };

        if (gradeValue != null) {
            // กรณีคำนวณได้
            var currentPoints = gradeValue * credit;
            totalPoints += currentPoints;
            totalCredits += credit;
            
            // ใช้ String.format ร่วมกับ IO.println เพื่อความสวยงาม
            IO.println(String.format("    -> คิดคะแนน: %.1f * %d = %.1f แต้ม", gradeValue, credit, currentPoints));

        } else {
            // กรณีเป็น E หรือเกรดผิด
            if ("E".equals(grade)) {
                IO.println("    -> เกรด E: ไม่นำมาคำนวณเกรดเฉลี่ย");
            } else {
                IO.println("    -> ข้าม: ไม่พบข้อมูลเกรด '" + grade + "'");
            }
        }
    }

    // 4. สรุปผล
    IO.println("\n-------------------------");
    
    if (totalCredits > 0) {
        var gpa = totalPoints / totalCredits;
        
        IO.println("หน่วยกิตรวมที่นำมาคิด: " + totalCredits);
        IO.println("คะแนนรวมทั้งหมด:      " + totalPoints);
        
        // ใช้ IO.println + String.format
        IO.println(String.format(">> เกรดเฉลี่ย (GPA) ของคุณคือ: %.2f <<", gpa));
        
    } else {
        IO.println("ไม่มีหน่วยกิตที่นำมาคำนวณได้");
    }
}