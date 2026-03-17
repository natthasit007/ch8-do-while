public class Rectangle {
    private int width;
    private int height;

    public Rectangle() {
        this.width = 4;
        this.height = 5;
    }

    public void setWidth(int w) {
        this.width = w;
    }
    public int getWidth() {
        return this.width;
    }

    public void setHeight(int height) {
        this.height = height;
    }
    public int getHeight() {
        return this.height;
    }

    public int calculateArea() {
        return this.width * this.height;
    }

    public int calculatePerimeter(int w, int h) {
        return  (2*w) + (2*h);
    }
}
