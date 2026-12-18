public class TriangleClassifier {
    public static String classifyTriangle(int a, int b, int c) {
        if (a <= 0 || b <= 0 || c <= 0) {
            return "Invalid Side";
        }
        if (a > 200 || b > 200 || c > 200) {
            return "Out of Range";
        }
        if (a + b <= c || a + c <= b || b + c <= a) {
            return "Not a Triangle";
        }
        if (a == b && b == c) {
            return "Equilateral";
        }
        if (a == b || b == c || a == c) {
            return "Isosceles";
        }
        return "Scalene";
    }
}
