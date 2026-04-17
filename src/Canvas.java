import java.awt.*;
import java.awt.image.BufferedImage;
import java.util.HashMap;
import java.util.List;

public class Canvas {
    BufferedImage mainCanvas;
    Graphics mainPen;

    BufferedImage background;
    LayerManager layers;

    int width, height;


    Canvas(Color color, int w, int h) {
        width = w;
        height = h;
        background = new BufferedImage(w, h, BufferedImage.TYPE_INT_RGB);
        Graphics pen1 = background.createGraphics();
        pen1.setColor(color);
        pen1.fillRect(0, 0, w, h);

        mainCanvas = new BufferedImage(w, h, BufferedImage.TYPE_INT_RGB);
        mainPen = mainCanvas.createGraphics();

        layers = new LayerManager(w, h);

        repaint();
    }

    public void repaint() {
        mainPen.drawImage(background, 0, 0, width, height, null);
//        for (Layer layer : layers) {
//            mainPen.drawImage(layer.getImg(), 0, 0, null);
//        }
    }

    public BufferedImage getMainCanvas() {
        repaint();
        return mainCanvas;
    }

    private class LayerManager {
        List<Layer> layers;
        HashMap<Integer, Boolean> layerNumbers;

        LayerManager(int w, int h) {

        }

        void add() {

        }
    }
}
