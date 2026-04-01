import java.awt.*;

public class RayCastingAlgorithm {
    public static String checkPoint(PolygonModel poly, double Mx, double My) {
        int count = 0;
        boolean onBoundary = false;

        for (int i = 0; i < poly.n; i++) {
            int j = (i + 1) % poly.n;
            double xi = poly.x[i], yi = poly.y[i];
            double xj = poly.x[j], yj = poly.y[j];

            double det = (Mx - xi) * (yj - yi) - (My - yi) * (xj - xi);
            double EPS = 1e-6;
            if (Math.abs(det) < EPS &&
                    Mx >= Math.min(xi, xj) && Mx <= Math.max(xi, xj) &&
                    My >= Math.min(yi, yj) && My <= Math.max(yi, yj)) {
                poly.color[i] = Color.cyan;
                onBoundary = true;
            }

            boolean intersect = (yi > My) != (yj > My);
            if (intersect) {
                double xint = xi + (My - yi) * (xj - xi) / (yj - yi);
                if (xint > Mx) {
                    count++;
                    poly.color[i] = Color.cyan;
                }
            }
        }
        if (onBoundary) return "Frontier";
        return (count % 2 == 1) ? "Inside" : "Outside";
    }
}
