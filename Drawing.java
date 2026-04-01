import javax.swing.*;
import java.awt.*;

public class Drawing extends Canvas {
    private boolean polygonClosed = false, polygonOpen = false, mousePressed = false;
    private int[] xPoints, yPoints;
    private Color[] edgeColors;
    private int pointCount = -1, mouseX, mouseY, totalPoints;
    private double mouseCoordX;
    private double mouseCoordY;
    private JTextField outputField;
    private PolygonModel polygon;
    private final Color ACCENT_PINK = new Color(220, 64, 142);
    private final Color ACCENT_ORANGE = new Color(237, 147, 12);

    public Drawing() {
        setSize(500, 500);
        xPoints = new int[0];
        yPoints = new int[0];
    }

    public void paint(Graphics g) {
        g.setColor(Color.BLACK);
        g.drawLine(0, 0, 500, 0);
        g.drawLine(0, 0, 0, 500);
        g.drawLine(500, 0, 500, 500);
        g.drawLine(0, 500, 500, 500);

        g.drawLine(calcX(-20), calcY(0), calcX(20), calcY(0));
        g.drawString("x", calcX(21), calcY(-1));
        g.drawLine(calcX(20) - 3, calcY(0) - 3, calcX(20), calcY(0));
        g.drawLine(calcX(20) - 3, calcY(0) + 3, calcX(20), calcY(0));

        g.drawLine(calcX(0), calcY(-20), calcX(0), calcY(20));
        g.drawString("y", calcX(-1), calcY(21));
        g.drawLine(calcX(0) + 3, calcY(20) + 3, calcX(0), calcY(20));
        g.drawLine(calcX(0) - 3, calcY(20) + 3, calcX(0), calcY(20));

        for (int i = 0; i < pointCount; i++) {
            g.setColor(ACCENT_PINK);
            g.fillOval(calcX(xPoints[i]) - 2, calcY(yPoints[i]) - 2, 5, 4);
        }

        for (int i = 1; i < pointCount; i++) {
            g.setColor(edgeColors[i - 1]);
            g.drawLine(calcX(xPoints[i - 1]), calcY(yPoints[i - 1]), calcX(xPoints[i]), calcY(yPoints[i]));
            edgeColors[i - 1] =ACCENT_PINK;
        }

        if (polygonClosed) {
            g.setColor(edgeColors[totalPoints - 1]);
            g.drawLine(calcX(xPoints[0]), calcY(yPoints[0]), calcX(xPoints[pointCount - 1]), calcY(yPoints[pointCount - 1]));
            edgeColors[totalPoints - 1] = ACCENT_PINK;
        }

        g.setColor(ACCENT_ORANGE);
        if (polygonClosed && mousePressed) g.drawLine(mouseX, mouseY, calcX(20), mouseY);

        g.setColor(ACCENT_PINK);
        if ((mousePressed) && (polygonClosed) && (polygonOpen)) {
            g.setColor(ACCENT_ORANGE);

            mouseCoordX = (mouseX - 250) / 10.0;
            mouseCoordY = (250 - mouseY) / 10.0;
            System.out.println("paint " + mouseX + " " + mouseY);
            g.drawLine(mouseX, mouseY, calcX(20), mouseY);

            String result = RayCastingAlgorithm.checkPoint(polygon, mouseCoordX, mouseCoordY);
            if ("Frontiera".equals(result)) {
                outputField.setText("Frontiera");
                for (int i = 0; i < totalPoints - 1; ++i)
                    edgeColors[i] = ACCENT_PINK;
            } else {
                outputField.setText(result);
            }

            polygonOpen = false;
            repaint();
        }
    }
    public void drawLine(int[] xInput, int[] yInput, int count) {
        pointCount = count + 1;
        xPoints = copyX(xInput);
        yPoints = copyY(yInput);
        repaint();
    }

    public void closePolygon() {
        polygonClosed = true;
        repaint();
    }

    public int[] copyX(int[] source) {
        xPoints = new int[pointCount];
        for (int i = 0; i < pointCount; i++)
            xPoints[i] = source[i];
        return xPoints;
    }

    public int[] copyY(int[] source) {
        yPoints = new int[pointCount];
        for (int i = 0; i < pointCount; i++)
            yPoints[i] = source[i];
        return yPoints;
    }

    public int calcX(int x) {
        return 250 + x * 10;
    }

    public int calcY(int y) {
        return 250 - y * 10;
    }

    public boolean mouseDown(Event e, int x, int y) {
        mouseX = x;
        mouseY = y;
        if (polygonClosed) mousePressed = true;
        polygonOpen = true;
        repaint();
        return true;
    }

    public void setN(int n) {
        totalPoints = n;
        edgeColors = new Color[n + 1];
    }

    public void setOutput(JTextField out) {
        outputField = out;
    }
    public void setPolygon(PolygonModel p) {
        this.polygon = p;
    }
}
