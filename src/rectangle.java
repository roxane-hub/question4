class rectangle extends Shape{
    double width;
    double length;
    public rectangle(double width, double length) {
        this.width = width;
        this.length = length;
    }
    @Override
    double calculateArea() {
        return length*width;
    }
}