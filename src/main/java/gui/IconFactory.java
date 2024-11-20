package gui;

import weapon.Weapon;

import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;

public class IconFactory {
  private static final String ICON_HUMAN = "lab6-icons/human.jpg";
  private static final String ICON_ALIEN = "lab6-icons/alien.jpg";
  private static final String ICON_PISTOL = "lab6-icons/pistol.jpg";
  private static final String ICON_CHAIN_GUN = "lab6-icons/chain_gun.jpg";
  private static final String ICON_PLASMA_CANNON = "lab6-icons/plasmacannon.jpg";
  private static final String ICON_DEFAULT = "lab6-icons/default.jpg";

  /**
   * Get LifeForm icon by string type.
   *
   * @param type "Human" or "Alien".
   * @return Scaled ImageIcon for the LifeForm.
   */
  public ImageIcon getLifeFormIcon(String type) {
    String path = switch (type.toLowerCase()) {
      case "human" -> ICON_HUMAN;
      case "alien" -> ICON_ALIEN;
      default -> ICON_DEFAULT;
    };
    return scaleIcon(new ImageIcon(path));
  }

  /**
   * Get Weapon icon by string type.
   *
   * @param type The weapon type (e.g., "Pistol", "ChainGun").
   * @return Scaled ImageIcon for the Weapon.
   */
  public ImageIcon getWeaponIcon(String type) {
    String iconPath = switch (type.toLowerCase()) {
      case "pistol" -> ICON_PISTOL;
      case "chaingun" -> ICON_CHAIN_GUN;
      case "plasmacannon" -> ICON_PLASMA_CANNON;
      default -> ICON_DEFAULT;
    };

    ImageIcon baseIcon = new ImageIcon(iconPath);
    return scaleIcon(baseIcon);
  }

  /**
   * Get Weapon icon with tint applied for attachments.
   *
   * @param weapon The weapon object.
   * @return Scaled and tinted ImageIcon for the Weapon.
   */
  public ImageIcon getWeaponIconWithAttachments(Weapon weapon) {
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

  private String getWeaponIconPath(Weapon weapon) {
    String weaponName = weapon.toString();
    if (weaponName.contains("Pistol")) {
      return ICON_PISTOL;
    } else if (weaponName.contains("ChainGun")) {
      return ICON_CHAIN_GUN;
    } else if (weaponName.contains("PlasmaCannon")) {
      return ICON_PLASMA_CANNON;
    } else {
      return ICON_DEFAULT;
    }
  }

  private Color getAttachmentColor(Weapon weapon) {
    String weaponDescription = weapon.toString();
    boolean hasScope = weaponDescription.contains(" +Scope");
    boolean hasStabilizer = weaponDescription.contains(" +Stabilizer");
    boolean hasPowerBooster = weaponDescription.contains(" +PowerBooster");

    if (hasScope && hasStabilizer) return new Color(128, 0, 128); // Purple
    if (hasScope && hasPowerBooster) return Color.ORANGE;
    if (hasStabilizer && hasPowerBooster) return Color.GREEN;
    if (hasScope) return Color.RED;
    if (hasStabilizer) return Color.BLUE;
    if (hasPowerBooster) return Color.YELLOW;

    return Color.WHITE; // Default color if no attachments
  }

  private ImageIcon scaleIcon(ImageIcon icon) {
    if (icon == null || icon.getImage() == null) {
      return new ImageIcon(ICON_DEFAULT);
    }
    Image img = icon.getImage().getScaledInstance(40, 40, Image.SCALE_SMOOTH);
    return new ImageIcon(img);
  }
}
