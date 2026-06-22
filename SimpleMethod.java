public class SimpleMethod {
    int a, b;
    int sum;
    public int add(int a, int b) {
        this.a = a;
        this.b = b;
        int sum = a + b;
        return sum;
    }

    public int square(int a) {
        this.a = a;
        int square = a * a;
        return square;
    }

    public double areaofCircle(double radius) {
        double areaofCircle = Math.PI * radius * radius;
        return areaofCircle;
    }
}