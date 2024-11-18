
package gui;
import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;
import environment.*;
import lifeform.*;
import recovery.*;
import weapon.*;
import exceptions.*;

@SuppressWarnings("CallToPrintStackTrace")
public class GameGUI extends JFrame implements EnvironmentObserver {
  private JButton[][] cellButtons;
  private JTextArea cellInfo;
  private Environment environment;
  private final IconFactory iconFactory;

  public GameGUI() {
    setTitle("Aliens vs Humans - Game Board");
    setSize(1000, 800);
    setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    setLayout(new BorderLayout());
    // Game Icon
    ImageIcon icon = new ImageIcon("lab6-icons/aliens_dark_descent.png");
    setIconImage(icon.getImage());

    iconFactory = new IconFactory();
    initializeEnvironment();
    initializePanels();
    populateData();
    setVisible(true);
  }

  private void initializeEnvironment() {
    try {
      if (environment != null) {
        environment.clearBoard();
      }
      environment = Environment.getEnvironment(10, 10);
      environment.addObserver(this);
    } catch (EnvironmentException e) {
      e.printStackTrace();
      System.err.println("Environment Error: " + e.getMessage());
    }
  }

  @Override
  public void updateCell(int row, int col) {
    updateCellDisplay(row, col);
  }

  @Override
  public void updateAll() {
    for (int row = 0; row < environment.getNumRows(); row++) {
      for (int col = 0; col < environment.getNumCols(); col++) {
        updateCellDisplay(row, col);
      }
    }
  }

  private void initializePanels() {
    // Information panel on the left
    JPanel infoPanel = new JPanel(new BorderLayout());
    cellInfo = new JTextArea(15, 20);
    cellInfo.setEditable(false);
    infoPanel.add(new JScrollPane(cellInfo), BorderLayout.CENTER);
    add(infoPanel, BorderLayout.WEST);

    // Grid panel
    JPanel gridPanel = new JPanel(new GridLayout(10, 10));
    cellButtons = new JButton[10][10];

    for (int row = 0; row < 10; row++) {
      for (int col = 0; col < 10; col++) {
        JButton cellButton = new JButton();
        cellButton.setPreferredSize(new Dimension(50, 50));
        cellButton.setBackground(Color.WHITE);
        cellButton.setOpaque(true);

        int updatedRow = row;
        int updatedCol = col;
        cellButton.addActionListener(e -> updateCellInfoPanel(updatedRow, updatedCol));

        gridPanel.add(cellButton);
        cellButtons[row][col] = cellButton;
      }
    }
    add(gridPanel, BorderLayout.CENTER);
    try { //adding the Legend
      add(new LegendPanel(), BorderLayout.EAST);
    } catch (RecoveryRateException e) {
      throw new RuntimeException(e);
    }
  }

  private void populateData() {
    try {
      // CELL(5,0)
      Human human = new Human("Human", 100, 10);
      human.setLocation(5, 0);
      Weapon pistol = new Pistol();
      pistol = new Scope(pistol);
      environment.addLifeForm(human, 5, 0);
      environment.addWeapon(pistol, 5, 0);
      updateCellDisplay(5, 0);

     // CELL(2,3)
      Alien alien = new Alien("Alien", 150); // No recovery
      alien.setLocation(2, 3);
      Weapon chainGun = new ChainGun();
      chainGun = new Stabilizer(chainGun);
      environment.addLifeForm(alien, 2, 3);
      environment.addWeapon(chainGun, 2, 3);
      updateCellDisplay(2, 3);

      //CELL (2,4)
      Alien alien2 = new Alien("Alien2", 150, new RecoveryLinear(5),2 );
      alien2.setLocation(2,4);
      environment.addLifeForm(alien2,2,4);
      updateCellDisplay(2,4);

      // CELL(4,4)
      Weapon plasmaCannon = new PlasmaCannon();
      plasmaCannon = new PowerBooster(plasmaCannon);
      environment.addWeapon(plasmaCannon, 4, 4);
      updateCellDisplay(4, 4);
      // CELL(4,4)
      Weapon p= new Pistol();
      p = new PowerBooster(new Stabilizer(p));
      environment.addWeapon(p, 4, 4);
      updateCellDisplay(4, 4);
    } catch (AttachmentException | RecoveryRateException e) {
      e.printStackTrace();
      JOptionPane.showMessageDialog(this, e.getMessage(), "Initialization Error", JOptionPane.ERROR_MESSAGE);
    }
  }

  private void updateCellDisplay(int row, int col) {
    JButton cellButton = cellButtons[row][col];
    cellButton.removeAll();

    JLayeredPane lp = new JLayeredPane();
    lp.setPreferredSize(new Dimension(50, 50));

    LifeForm lifeForm = environment.getLifeForm(row, col);

    // Adding LifeForm icon and health bar
    if (lifeForm != null) {
      JLabel lifeFormLabel = new JLabel(iconFactory.getLifeFormIcon(lifeForm));
      lifeFormLabel.setBounds(5, 5, 40, 40); // position of the lf
      lp.add(lifeFormLabel, Integer.valueOf(1));

      int health = lifeForm.getCurrentLifePoints();
      int maxHealth = 100; // default max health
      JLabel healthBar = createHealthBar(health, maxHealth);
      healthBar.setBounds(5, 35, 40, 5); // health bar below lf
      lp.add(healthBar, Integer.valueOf(2));
    }

    Weapon[] weapons = environment.getWeapons(row, col);

    // setting weapon icons
    if (weapons.length > 0) {
      for (int i = 0; i < weapons.length; i++) {

        JLabel weaponLabel = new JLabel(iconFactory.getWeaponIcon(weapons[i]));
        int offsetX = 5 + i * 21; //spacing them
        int offsetY = 50; // place near the bottom
        weaponLabel.setBounds(offsetX, offsetY, 20, 20); // Proper size and position
        lp.add(weaponLabel, Integer.valueOf(0));
      }
    }

    cellButton.add(lp, BorderLayout.CENTER);
    cellButton.revalidate();
    cellButton.repaint();
  }

  private JLabel createHealthBar(int health, int maxHealth) {
    int width = 30; // width of the bar
    int height = 3; // Height of the bar
    int greenWidth = (int) (width * ((double) health / maxHealth)); //scaled width for green
    //
    //image for the health bar
    BufferedImage barImage = new BufferedImage(width, height, BufferedImage.TYPE_INT_ARGB);
    Graphics2D g = barImage.createGraphics();

    // lost health with red background
    g.setColor(Color.RED);
    g.fillRect(0, 0, width, height);

    // remaining health
    g.setColor(Color.GREEN);
    g.fillRect(0, 0, greenWidth, height);

    g.dispose();

    return new JLabel(new ImageIcon(barImage));
  }


  private void updateCellInfoPanel(int row, int col) {
    for (JButton[] cellButton : cellButtons) {
      for (JButton jButton : cellButton) {
        jButton.setBackground(Color.WHITE); // Reset all buttons
      }
    }
    cellButtons[row][col].setBackground(Color.LIGHT_GRAY);

    cellInfo.setText("Cell (" + row + ", " + col + ")\n");
    LifeForm lifeForm = environment.getLifeForm(row, col);

    if (lifeForm != null) {
      cellInfo.append("LifeForm: " + lifeForm.getName() + "\n");
      cellInfo.append("Life Points: " + lifeForm.getCurrentLifePoints() + "\n");
      if (lifeForm instanceof Human human) {
        cellInfo.append("Armor: " + human.getArmorPoints() + "\n");
      } else if (lifeForm instanceof Alien alien) {
        cellInfo.append("Max Life Points: " + alien.getMaxLifePoints() + "\n");
      }
    } else {
      cellInfo.append("LifeForm: None\n");
    }

    Weapon[] weapons = environment.getWeapons(row, col);

    if (weapons.length > 0) {
      cellInfo.append("Weapons:\n");
      for (Weapon weapon : weapons) {
        cellInfo.append(weapon.toString() + "\n");
        cellInfo.append("Ammo: " + weapon.getCurrentAmmo() + "/" + weapon.getMaxAmmo() + "\n");
      }
    } else {
      cellInfo.append("Weapons: None\n");
    }
  }

  public static void main(String[] args) {
    SwingUtilities.invokeLater(GameGUI::new);
  }
}
