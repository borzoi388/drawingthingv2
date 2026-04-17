import java.awt.image.BufferedImage;

public class Layer {
    BufferedImage layer;
    String name;
    double opacity;

    Layer(BufferedImage layer, String name) {
        this.layer = layer;
        this.name = name;
        opacity = 1.0;
    }

    BufferedImage getImg() {
        return layer;
    }
}
