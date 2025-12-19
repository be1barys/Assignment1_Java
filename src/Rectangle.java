public class Rectangle {
    private double width;
    private double height;
    private int id;
    private static int idGen;

    public Rectangle() {
        this.width = 1.0;
        this.height = 1.0;
        this.idGen += 1;
    }
    public Rectangle(double width, double height) {
        this.width = width;
        this.height = height;
        this.idGen += 1;
    }

    public double getHeight() {
        return height;
    }

    public void setHeight(double height) {
        if (height <= 0){
            System.out.println("Invalid number, height cannot be negative");
        }
        else this.height = height;
    }

    public double getWidth(){
        return width;
    }
    public void setWidth(double width){
        if (width <= 0){
            System.out.println("Invalid number, width cannot be negative");
        }
        else this.width = width;
    }

    public double findArea(){
        return this.width * this.height;
    }
    public double perimetr(){
        return 2*(this.width + this.height);
    }

    public String toString(){
        return "ID: " + id + ", width: " + width + ", height: " + height;
    }

}
