class circle extends Shape {
     double radius;
    circle(double radius) {
        this.radius = radius;
    }

    @Override
    double calculateArea() {
        return Math.PI*radius*radius ;
    }
}