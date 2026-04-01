import java.awt.Color;

public class PolygonModel {
    public double[] x;
    public double[] y;
    public Color[] color;
    public int n;

    public PolygonModel(int maxPoints) {
        x = new double[maxPoints];
        y = new double[maxPoints];
        color = new Color[maxPoints];
        n = 0;
    }

    public void addPoint(double px, double py) {
        if (n < x.length) {
            x[n] = px;
            y[n] = py;
            color[n] = Color.black;
            n++;
        }
    }

    public void reset() {
        n = 0;
    }
}
