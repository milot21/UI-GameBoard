package command;


import environment.Environment;
import exceptions.EnvironmentException;
import exceptions.WeaponException;
import lifeform.LifeForm;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Remote extends JFrame {
  Environment env;
  LifeForm lf;


  Command turnNorth;
  Command turnEast;
  Command turnSouth;
  Command turnWest;
  Command reload;
  Command pickup1;
  Command pickup2;
  Command drop;
  Command move;
  Command attack;

  public Remote() {

    try {

      JFrame frame = new JFrame("Game UI");
      frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
      frame.setSize(400, 400);
      frame.setLayout(new BorderLayout());

      JPanel movementPanel = new JPanel(new GridLayout(3, 3));
      JButton northButton = new JButton("North");
      JButton southButton = new JButton("South");
      JButton eastButton = new JButton("East");
      JButton westButton = new JButton("West");
      JButton centerButton = new JButton("Move");

      movementPanel.add(new JLabel());
      movementPanel.add(northButton);
      movementPanel.add(new JLabel());
      movementPanel.add(westButton);
      movementPanel.add(centerButton);
      movementPanel.add(eastButton);
      movementPanel.add(new JLabel());
      movementPanel.add(southButton);
      movementPanel.add(new JLabel());

      frame.add(movementPanel, BorderLayout.CENTER);

      JPanel weaponPanel1 = new JPanel(new GridLayout(1, 2));
      JButton reloadButton = new JButton("Reload");
      JButton dropButton = new JButton("Drop Weapon");
      JPanel weaponPanel2 = new JPanel(new GridLayout(1, 1));
      JButton attackButton = new JButton("Attack");
      JPanel weaponPanel3 = new JPanel(new GridLayout(1, 2));
      JButton weapon1Button = new JButton("Weapon 1");
      JButton weapon2Button = new JButton("Weapon 2");

      JPanel leftPanel = new JPanel(new GridLayout(3, 1));

      weaponPanel3.add(weapon1Button);
      weaponPanel3.add(weapon2Button);
      weaponPanel2.add(attackButton);
      weaponPanel1.add(reloadButton);
      weaponPanel1.add(dropButton);

      frame.add(leftPanel, BorderLayout.WEST);
      leftPanel.add(weaponPanel1, BorderLayout.NORTH);
      leftPanel.add(weaponPanel2, BorderLayout.CENTER);
      leftPanel.add(weaponPanel3, BorderLayout.SOUTH);


      ActionListener buttonListener = new ActionListener() {
        @Override
        public void actionPerformed(ActionEvent e) {
          String action = e.getActionCommand();
          try {
            if (action.equals("North")) {
              turnNorth.execute();
              System.out.println(lf.getDirection());
            }
            else if (action.equals("South")) {
              turnSouth.execute();
              System.out.println(lf.getDirection());
            }
            else if (action.equals("East")) {
              turnEast.execute();
              System.out.println(lf.getDirection());
            }
            else if (action.equals("West")) {
              turnWest.execute();
              System.out.println(lf.getDirection());
            }
            else if (action.equals("Move")) {
              move.execute();
              System.out.println(lf.getRow() + " " + lf.getCol());
            }
            else if (action.equals("Reload")) {
              reload.execute();
            }
            else if (action.equals("Drop Weapon")) {
              drop.execute();
            }
            else if (action.equals("Weapon 1")) {
              pickup1.execute();
            }
            else if (action.equals("Weapon 2")) {
              pickup2.execute();
              System.out.println(lf.toString());
            } else if(action.equals("Attack")) {
              if (attack != null){
                attack.execute();
              } else { System.out.println("Attack Failed: Opponent outof range");}
            }
          } catch (WeaponException ex) {
            throw new RuntimeException(ex);
          }
        }
      };

      northButton.addActionListener(buttonListener);
      southButton.addActionListener(buttonListener);
      eastButton.addActionListener(buttonListener);
      westButton.addActionListener(buttonListener);
      centerButton.addActionListener(buttonListener);
      weapon1Button.addActionListener(buttonListener);
      weapon2Button.addActionListener(buttonListener);
      attackButton.addActionListener(buttonListener);
      reloadButton.addActionListener(buttonListener);
      dropButton.addActionListener(buttonListener);

      frame.setVisible(true);
    } catch (Exception e) {
      e.printStackTrace();
    }
  }

  public void updateSelection() throws EnvironmentException {
    env = Environment.getEnvironment(10, 10);
    lf = env.getLifeFormSelected();

    if (lf != null) {
      turnNorth = new TurnNorthCmd(lf);
      turnEast = new TurnEastCmd(lf);
      turnSouth = new TurnSouthCmd(lf);
      turnWest = new TurnWestCmd(lf);
      reload = lf.hasWeapon() ? new ReloadCmd(lf.getWeapon()) : null;
      pickup1 = new PickupWeapon1(lf, env.getCellSelected().getWeapon1(), env);
      pickup2 = new PickupWeapon2(lf, env.getCellSelected().getWeapon2(), env);
      drop = lf.hasWeapon() ? new DropWeaponCmd(lf, env) : null;
      move = new MoveCmd(lf);
      //attack = new AttackCmd(lf, , env);
      LifeForm opponent = lf.findOpponent(lf);
      if (opponent != null) {
        int distance = (int) env.getDistance(lf, opponent);
        attack = new AttackCmd(lf,  distance, env);
      } else {
        attack = null; // No opponent to attack
      }
    }
  }

  public static void main(String[] args) {
    SwingUtilities.invokeLater(Remote::new);
  }
}
