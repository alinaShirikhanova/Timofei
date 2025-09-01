package lesson18;

public class StudentManager {
    private Student[] students;

    public int getStudents() {
        return Student.getCntStudent();
    }

    public double getTopAverageGrade() {
        double max = 2;
        for (Student student : students) {
            double averageGrade = student.calculateAverageGrade();
            if (max < averageGrade)
                max = averageGrade;
        }
        return max;
    }
    public double getBottomAverageGrade() {
        double min = 5;
        for (Student student : students) {
            double averageGrade = student.calculateAverageGrade();
            if (min < averageGrade)
                min = averageGrade;
        }
        return min;
    }
    public double getAllAverageGrade() {
        double amountPoint = 0;
        for (Student student : students) {
            amountPoint += student.calculateAverageGrade();
        }
        return amountPoint / Student.getCntStudent();
    }

    public int getSuitableStudent(double threshold) {
        int cnt = 0;
        for (Student student : students) {
            if (student.calculateAverageGrade() >= threshold) {
                cnt++;
            }
        }
        return cnt;
    }

    public double[] getSortedArrayStudent() {
        double[] arrStudent = new double[Student.getCntStudent()];
        for (int i = 0; i < Student.getCntStudent(); i++) {
            arrStudent[i] = students[i].calculateAverageGrade();
        }
        for (int i = 0; i < arrStudent.length - 1; i++) {
            int minIndex = i;
            for (int j = i + 1; j < arrStudent.length; j++) {
                if (arrStudent[j] < arrStudent[minIndex]) {
                    minIndex = j;
                }
            }
            if (minIndex != i) {
                double temp = arrStudent[minIndex];
                arrStudent[minIndex] = arrStudent[i];
                arrStudent[i] = temp;
            }
        }
        return arrStudent;
    }
}
