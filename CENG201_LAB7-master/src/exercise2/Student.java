/* Name  : İlke Deniz Karakaş
   Id    : 240444405
   Date  : 30.11.2026
 */
package exercise2;
class Student {
    int studentId;
    String name;
    int grade;

    public Student(int studentId, String name, int grade) {
        this.studentId = studentId;
        this.name = name;
        this.grade = grade;
    }

    public String toString() {
        return studentId + " - " + name + " - " + grade;
    }
}
