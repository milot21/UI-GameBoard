package gui;

import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;

public class LegendPanel extends JPanel {

  public LegendPanel() {
    IconFactory iconFactory = new IconFactory();
    setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));

    // Add legend items using strings
    add(createLegendItem("LifeForm: Human", iconFactory.getLifeFormIcon("Human")));
    add(createLegendItem("LifeForm: Alien", iconFactory.getLifeFormIcon("Alien")));
    add(createLegendItem("Plasma Cannon", iconFactory.getWeaponIcon("PlasmaCannon")));
    add(createLegendItem("Chain Gun", iconFactory.getWeaponIcon("ChainGun")));
    add(createLegendItem("Pistol", iconFactory.getWeaponIcon("Pistol")));

    // Add attachments
    add(createLegendItem("Scope", createColorIcon(Color.RED)));
    add(createLegendItem("Stabilizer", createColorIcon(Color.BLUE)));
    add(createLegendItem("Power Booster", createColorIcon(Color.YELLOW)));
  }

  private JPanel createLegendItem(String description, Icon icon) {
    JPanel panel = new JPanel(new BorderLayout());
    JLabel descriptionLabel = new JLabel(description);
    JLabel iconLabel = new JLabel(icon);

    // Adjust alignment and spacing
    descriptionLabel.setHorizontalAlignment(SwingConstants.LEFT);
    iconLabel.setHorizontalAlignment(SwingConstants.RIGHT);

    panel.add(descriptionLabel, BorderLayout.CENTER);
    panel.add(iconLabel, BorderLayout.EAST);
    return panel;
  }
  private Icon createColorIcon(Color color) {
    int size = 20; // Circle size
    BufferedImage image = new BufferedImage(size, size, BufferedImage.TYPE_INT_ARGB);
    Graphics2D g = image.createGraphics();

    g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

    // Draw the colored circle
    g.setColor(color);
    g.fillOval(0, 0, size, size);

    g.dispose();
    return new ImageIcon(image);
  }
}

