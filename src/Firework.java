class Firework implements Runnable {

    double x, y;
    String color;
    int lines;
    int length;
    int wave;

    public Firework(double x, double y, String color,
                    int lines, int length, int wave) {
        this.x = x;
        this.y = y;
        this.color = color;
        this.lines = lines;
        this.length = length;
        this.wave = wave;
    }

    public void run() {
        Turtle t = new Turtle();
        t.penColor(color);
        t.width(2);
        t.speed(0.5);

        double angleStep = 360.0 / lines;

        for (int i = 0; i < lines; i++) {
            t.up();
            t.setPosition(x, y);
            t.down();

            t.setDirection(i * angleStep);

            double dynamicLength =
                    length + Math.sin(Math.toRadians(i * wave)) * 30;

            t.forward(dynamicLength);
        }
    }
}
