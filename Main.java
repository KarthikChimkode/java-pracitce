public class Main {
    public static void main(String[] args) {
        Student student1 = new Student("Bunny", 26);
        SimpleMethod simpleMethod = new SimpleMethod();
        student1.displayInfo();

        int result = simpleMethod.add(5, 10);
        System.out.println("Result: " + result);

        int squareResult = simpleMethod.square(4);
        System.out.println("Square Result: " + squareResult);

        int areaOfCircleResult = (int) simpleMethod.areaofCircle(3);
        System.out.println("Area of Circle Result: " + areaOfCircleResult);
    }
}
    

