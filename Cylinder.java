public class Cylinder extends Shape {

    private double radius;
    private double height;

    public Cylinder(double radius, double height) {
        this.radius = radius;
        this.height = height;
    }

    @Override
    public double surface_area() {
        // Total surface area = 2πr^2 + 2πrh
        return 2.0 * Math.PI * radius * radius + 2.0 * Math.PI * radius * height;
    }

    @Override
    public double volume() {
        // Volume = πr^2h
        return Math.PI * radius * radius * height;
    }

    @Override
    public String toString() {
        return "Cylinder\n"
                + "Radius: " + radius + "\n"
                + "Height: " + height + "\n"
                + "Surface Area: " + String.format("%.4f", surface_area()) + "\n"
                + "Volume: " + String.format("%.4f", volume()) + "\n";
    }
}
