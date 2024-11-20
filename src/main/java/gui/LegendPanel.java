package gui;

import javax.swing.*;
import java.awt.*;

import exceptions.RecoveryRateException;
import weapon.*;
import lifeform.*;

public class LegendPanel extends JPanel {

  public LegendPanel() {
    IconFactory iconFactory = new IconFactory();
    setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));

    // Add legend items
    add(createLegendItem("LifeForm: Human", iconFactory.getLifeFormIcon(new Human("Example", 100, 10))));
    try {
      add(createLegendItem("LifeForm: Alien", iconFactory.getLifeFormIcon(new Alien("Example", 150))));
    } catch (RecoveryRateException e) {
      throw new RuntimeException(e);
    }

    add(createLegendItem("Plasma Cannon", iconFactory.getWeaponIcon(new PlasmaCannon())));
    add(createLegendItem("Chain Gun", iconFactory.getWeaponIcon(new ChainGun())));
    add(createLegendItem("Pistol", iconFactory.getWeaponIcon(new Pistol())));

    // Attachments
    add(createLegendItem("Scope", iconFactory.getWeaponIcon(new Scope(new PlasmaCannon()))));
    add(createLegendItem("Stabilizer", iconFactory.getWeaponIcon(new Stabilizer(new PlasmaCannon()))));
    add(createLegendItem("Power Booster", iconFactory.getWeaponIcon(new PowerBooster(new PlasmaCannon()))));
  }

  private JPanel createLegendItem(String description, Icon icon) {
    JPanel panel = new JPanel(new BorderLayout());
    JLabel descriptionLabel = new JLabel(description);
    JLabel iconLabel = new JLabel(icon);

    //Adjust alignment and spacing
    descriptionLabel.setHorizontalAlignment(SwingConstants.LEFT);
    iconLabel.setHorizontalAlignment(SwingConstants.RIGHT);

    panel.add(descriptionLabel, BorderLayout.CENTER);
    panel.add(iconLabel, BorderLayout.EAST);
    return panel;
  }
}

