public class pro {
    private double radius;

    public void setRadius(double radius) {
            this.radius = radius;
    }

    public double getArea() {
        return 3.14 * radius * radius;
    }

    public double getCircumference() {
        return 2 * 3.14 * radius;
    }

    public static void main(String[] args) {
        pro circle = new pro();
        circle.setRadius(7);
        System.out.println("Area: " + circle.getArea());
        System.out.println("Circumference: " + circle.getCircumference());
    }
}
