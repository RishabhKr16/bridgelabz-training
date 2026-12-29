public class EmployeeBonus {
    static double[][] generateEmployees(int count) {
        double[][] data = new double[count][2];
        for (int i = 0; i < count; i++) {
            data[i][0] = 10000 + (int)(Math.random() * 90000);
            data[i][1] = (int)(Math.random() * 11);
        }
        return data;
    }
    static double[][] calculateNewSalaryAndBonus(double[][] employees) {
        double[][] result = new double[employees.length][2];
        for (int i = 0; i < employees.length; i++) {
            double rate = employees[i][1] > 5 ? 0.05 : 0.02;
            result[i][0] = employees[i][0] * (1 + rate);
            result[i][1] = employees[i][0] * rate;
        }
        return result;
    }
    static void display(double[][] oldData, double[][] newData) {
        double oldSum=0, newSum=0, bonusSum=0;
        System.out.println("Employee\tYears\tOld Salary\tBonus\tNew Salary");
        for (int i=0; i<oldData.length; i++) {
            oldSum += oldData[i][0]; newSum += newData[i][0]; bonusSum += newData[i][1];
            System.out.printf("%d\t%.0f\t%.2f\t%.2f\t%.2f%n", i+1, oldData[i][1], oldData[i][0], newData[i][1], newData[i][0]);
        }
        System.out.printf("Totals:\t\t%.2f\t%.2f\t%.2f%n", oldSum, bonusSum, newSum);
    }
    public static void main(String[] args) {
        double[][] employees = generateEmployees(10);
        display(employees, calculateNewSalaryAndBonus(employees));
    }
}