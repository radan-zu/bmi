public class Main {
    public static void main(String[] args) {
        BmiService bmiService = new BmiService();
        int result = bmiService.calculate(98, 1.87);
        System.out.println("BMI: " + result);
    }
}