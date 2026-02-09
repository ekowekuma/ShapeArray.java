public class Cone extends Shape {

    private double radius;
    private double height;

    public Cone(double radius, double height) {
        this.radius = radius;
        this.height = height;
    }

    @Override
    public double surface_area() {
        // Total surface area = πr(r + l), where l = sqrt(r^2 + h^2)
        double slantHeight = Math.sqrt(radius * radius + height * height);
        return Math.PI * radius * (radius + slantHeight);
    }

    @Override
    public double volume() {
        // Volume = (1/3)πr^2h
        return (1.0 / 3.0) * Math.PI * radius * radius * height;
    }

    @Override
    public String toString() {
        return "Cone\n"
                + "Radius: " + radius + "\n"
                + "Height: " + height + "\n"
                + "Surface Area: " + String.format("%.4f", surface_area()) + "\n"
                + "Volume: " + String.format("%.4f", volume()) + "\n";
    }
}
