class triangle extends Shape{
    double base;
    double height;
    public triangle(double base, double height){
        this.base = base;
    }

    @Override
    double calculateArea() {
        return 0.5*base*height;
    }
}