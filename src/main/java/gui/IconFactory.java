package gui;

import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;

import weapon.*;
import lifeform.*;

public class IconFactory {

  public ImageIcon getLifeFormIcon(LifeForm lifeForm) {
    String path = lifeForm instanceof Human ? "lab6-icons/human.jpg" : "lab6-icons/alien.jpg";
    return scaleIcon(new ImageIcon(path));
  }


  public ImageIcon getWeaponIcon(Weapon weapon) {
    String iconPath = getWeaponIconPath(weapon);
    ImageIcon baseIcon = new ImageIcon(iconPath);
    Color tint = getAttachmentColor(weapon);

    // Scale the weapon icon
    int iconWidth = baseIcon.getIconWidth() / 7;
    int iconHeight = baseIcon.getIconHeight() / 7;

    // Create a tinted weapon icon
    BufferedImage tintedIcon = new BufferedImage(iconWidth, iconHeight, BufferedImage.TYPE_INT_ARGB);
    Graphics2D g = tintedIcon.createGraphics();

    // draw base weapon icon
    g.drawImage(baseIcon.getImage(), 0, 0, iconWidth, iconHeight, null);

    // add tint based on attachments
    g.setColor(new Color(tint.getRed(), tint.getGreen(), tint.getBlue(), 100)); // Transparent tint
    g.fillOval(0, 0, iconWidth, iconHeight); // Circular overlay for the tint

    g.dispose();
    return new ImageIcon(tintedIcon);
  }

  private Color getAttachmentColor(Weapon weapon) {
    String weaponDescription = weapon.toString();
    boolean hasScope = weaponDescription.contains("Scope");
    boolean hasStabilizer = weaponDescription.contains("Stabilizer");
    boolean hasPowerBooster = weaponDescription.contains("PowerBooster");

    if (hasScope && hasStabilizer) return new Color(128, 0, 128); // Purple
    if (hasScope && hasPowerBooster) return Color.ORANGE;
    if (hasStabilizer && hasPowerBooster) return Color.GREEN;
    if (hasScope) return Color.RED;
    if (hasStabilizer) return Color.BLUE;
    if (hasPowerBooster) return Color.YELLOW;

    return Color.WHITE; // Default color if no attachments
  }
  private String getWeaponIconPath(Weapon weapon) {
    String weaponName = weapon.toString();
    if (weaponName.contains("Pistol")) {
      return "lab6-icons/pistol.jpg";
    } else if (weaponName.contains("ChainGun")) {
      return "lab6-icons/chain_gun.jpg";
    } else if (weaponName.contains("PlasmaCannon")) {
      return "lab6-icons/plasmacannon.jpg";
    } else {
      return null;
    }
  }

  private ImageIcon scaleIcon(ImageIcon icon) {
    Image img = icon.getImage().getScaledInstance(40, 40, Image.SCALE_SMOOTH);
    return new ImageIcon(img);
  }
}

