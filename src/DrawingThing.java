import javax.swing.*;
import java.awt.*;
import java.awt.event.ComponentEvent;
import java.awt.event.ComponentListener;
import java.awt.image.BufferedImage;

public class DrawingThing {
    MainFrame mainFrame;
    CanvasPanel canvasPanel;
    ControlPanel controlPanel;

    Canvas canvas;
    Canvas defaultCanvas;

    //Consts for testing :3
    int FRAME_HEIGHT = 500, FRAME_WIDTH = 800;
    int CANVAS_HEIGHT = 10, CANVAS_WIDTH = 10;
    Color BG_COLOR = Color.green;

    DrawingThing() {
        mainFrame = new MainFrame();
    }

    private class MainFrame extends JFrame {
        MainFrame() {
            super("DrawingThing v2");
            setLocationRelativeTo(null);
            setSize(FRAME_WIDTH, FRAME_HEIGHT);
            setDefaultCloseOperation(DISPOSE_ON_CLOSE);
            setLayout(new BorderLayout());

            createCanvas(CANVAS_WIDTH, CANVAS_HEIGHT, BG_COLOR);

            canvasPanel = new CanvasPanel();
            controlPanel = new ControlPanel();

            add(canvasPanel, BorderLayout.CENTER);
            add(controlPanel, BorderLayout.WEST);

            setVisible(true);
            canvasPanel.resize();
        }
    }

    void createCanvas(int w, int h, Color color) {
        canvas = new Canvas(color, w, h);
        defaultCanvas = canvas;
    }

    private class CanvasPanel extends JPanel implements ComponentListener {
        int imageWidth, imageHeight, offsetX, offsetY;

        CanvasPanel() {
            addComponentListener(this);
        }

        protected void paintComponent(Graphics g) {
            g.setColor(Color.darkGray);
            g.fillRect(0, 0, getWidth(), getHeight());
            g.drawImage(canvas.getMainCanvas(), offsetX, offsetY, imageWidth, imageHeight, null);
        }

        void resize() {
            BufferedImage image = canvas.getMainCanvas();

            Dimension size = getSize();
            if (size.width/size.height < image.getWidth()/image.getHeight()) {
                imageWidth = size.width;
                imageHeight = image.getHeight() * size.width / image.getWidth();
            } else {
                imageHeight = size.height;
                imageWidth = image.getHeight() * size.height / image.getHeight();
            }
            offsetX = (size.width - imageWidth) / 2;
            offsetY = (size.height - imageHeight) / 2;

            repaint();
        }


        public void componentResized(ComponentEvent e) {
            resize();
        }
        public void componentMoved(ComponentEvent e) {}
        public void componentShown(ComponentEvent e) {}
        public void componentHidden(ComponentEvent e) {}
    }

    private class ControlPanel extends JPanel {
        ControlPanel() {

        }
    }
}
