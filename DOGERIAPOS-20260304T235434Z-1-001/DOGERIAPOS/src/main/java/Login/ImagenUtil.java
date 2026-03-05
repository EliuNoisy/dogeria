
package Login;

import java.awt.*;
import java.awt.image.BufferedImage;
import javax.swing.*;

public class ImagenUtil {

    public static ImageIcon escalarImagenConCalidad(ImageIcon iconoOriginal, int ancho, int alto) {
        Image imagen = iconoOriginal.getImage();
        BufferedImage imagenEscalada = new BufferedImage(ancho, alto, BufferedImage.TYPE_INT_ARGB);

        Graphics2D g2d = imagenEscalada.createGraphics();
        g2d.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BILINEAR); // Suavizado
        g2d.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2d.drawImage(imagen, 0, 0, ancho, alto, null);
        g2d.dispose();

        return new ImageIcon(imagenEscalada);
    }
}

